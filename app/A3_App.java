// COMP 3005 Assignment 3
// Natalia Fomenko, 100909652
// A3_App Database Application - Students table

// Import the libraries
import java.sql.*;
import java.util.Scanner;
import java.util.Date;
import java.text.SimpleDateFormat;

// Define global variables
private Connection connection;// to connect to Postgres database
private final Scanner scanner = new Scanner(System.in); // to get user input

/*
Set up the connection with Postgres database
If the connection is not null, perform the control flow
Otherwise, print an error
 */
void main() {
    // 	Set up the connection with Postgres database
    String url = "jdbc:postgresql://localhost:5432/A3_App"; // port 5432
    String user = "postgres";
    String password = "admin"; // my password
    try {
        // upload the driver
        Class.forName("org.postgresql.Driver");

        // make the connection
        connection = DriverManager.getConnection(url, user, password);

        if (connection != null) {
            // If the connection is not null, perform the control flow
            System.out.println("Connected to the database");
            controlFlow();
            connection.close();
            scanner.close();
        } else {
            // Otherwise, print an error
            System.out.println("ERROR: Failed to connect to the database");
        } // end if-else
    } // end try
    catch (Exception e) {
        System.out.println("ERROR: main");
    } // end catch
} // end main

/*
In a loop -
Print the menu
Ask for user choice
Depending on the user choice, perform one of five (5) options for the students table
(0 to exit)
*/
public void controlFlow () {

    int choice = 100; // user choice

    while (choice != 0) {
        // Print the menu
        System.out.println("\nMENU ");
        System.out.println("(1) Display all records from the students table (getAllStudents)");
        System.out.println("(2) Insert a new student record into the students table (addStudent)");
        System.out.println("(3) Update the email address for a student (updateStudentEmail)");
        System.out.println("(4) Delete the record of a student (deleteStudent)");
        System.out.println("(0) Exit");

        try {
            // Ask for user choice
            System.out.println("Please choose one of the options above:");
            try {
                choice = scanner.nextInt();
                scanner.nextLine(); // consume the leftover newline
            } // end try
            catch (Exception e) {
                System.out.println("ERROR: controlFlow");
            } // end catch

            // Depending on the user choice, perform one of five (5) options for the students table
            switch (choice) {
                case 0:
                    // (0) Exit
                    System.out.println("Goodbye");
                    break;

                case 1:
                    // (1) Display all records from the students table
                    getAllStudents();
                    break;

                case 2:
                    // (2) Insert a new student record into the students table
                    // get user input - first name
                    System.out.print("Please enter student first name: ");
                    String first_name = scanner.nextLine();

                    // get user input - last name
                    System.out.print("Please enter student last name: ");
                    String last_name = scanner.nextLine();

                    // get user input - email
                    System.out.print("Please enter student email: ");
                    String email = scanner.nextLine();

                    // get user input - enrollment date
                    System.out.print("Please enter the enrollment date (yyyy-mm-dd): ");
                    String enrollment_date = scanner.nextLine();

                    // add the new student record
                    addStudent(first_name, last_name, email, enrollment_date);

                    break;

                case 3:
                    // (3) Update the email address for a student
                    // get user input - student ID
                    System.out.print("Please enter the student ID: ");
                    int student_id = scanner.nextInt();
                    scanner.nextLine(); // consume the leftover newline character

                    // get user input - new email for the student
                    System.out.print("Please enter the new email: ");
                    String new_email = scanner.nextLine();

                    // update student email
                    updateStudentEmail(student_id, new_email);
                    break;

                case 4:
                    // (4) Delete the record of a student
                    // get user input - student ID
                    System.out.print("Please enter the student ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine(); // consume the leftover newline character

                    // delete student
                    deleteStudent(id);
                    break;

                default:
                    // ERROR: invalid choice
                    System.out.println("ERROR: controlFlow ()");
                    break;
            } // end switch
        } // end try
        catch (Exception e) {
            System.out.println("ERROR: controlFlow");
        } // end catch
    } // end while
} // end controlFlow

/*
Display all records from the students table
in: --
out: --
in/out: --

Returns: --
*/
public void getAllStudents() {
    try {
        // Create statement
        Statement statement = connection.createStatement();

        // Define the query
        // language=SQL
        String query = "SELECT * FROM students";

        // Get the results
        ResultSet resultSet = statement.executeQuery(query);

        // Display all records from the students table
        System.out.println("\nSTUDENTS TABLE:");

        // get data from the corresponding columns and print on the screen
        while (resultSet.next()) {
            System.out.print(resultSet.getInt("student_id")+ " \t");
            System.out.print(resultSet.getString("first_name")+ " \t");
            System.out.print(resultSet.getString("last_name")+ " \t");
            System.out.print(resultSet.getString("email")+ " \t");
            System.out.println(resultSet.getDate("enrollment_date"));
        } // end while
    } // end try
    catch (SQLException e) {
        System.out.println("ERROR: getAllStudents");
    } // end catch
} // end getAllStudents

/*
Insert a new student record into the students table

in first_name: student first name
in last_name: student last name
in email: student email
in enrollment_date: student enrollment date

Returns: --
*/
public void addStudent(String first_name, String last_name, String email, String enrollment_date) {
    try {
        // Create the prepared statement
        java.sql.PreparedStatement statement = connection.prepareStatement(
                "INSERT INTO students (first_name, last_name, email, enrollment_date) VALUES (?, ?, ?, ?)"
        );
        // prepare first name
        statement.setString(1, first_name);

        // prepare last name
        statement.setString(2, last_name);

        // prepare email
        statement.setString(3, email);

        // prepare date
        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
        Date date = format.parse(enrollment_date);
        java.sql.Date sqlDate = new java.sql.Date(date.getTime());
        statement.setDate(4, sqlDate);

        //  Insert the prepared student record into the students table
        statement.executeUpdate();
    } // end try
    catch (Exception e) {
        System.out.println("ERROR: addStudent");
    } // end catch
} // end addStudent

/*
Update the email address for a student

in student_id: student id
in new_email: new email of the student

Returns: --
*/
public void updateStudentEmail(int student_id, String new_email) {
    try {
        // Create the prepared statement
        PreparedStatement statement = connection.prepareStatement(
                "UPDATE students SET email = ? WHERE student_id = ?"
        );

        // prepare new email
        statement.setString(1, new_email);

        // prepare student id
        statement.setInt(2, student_id);

        // Update the student email
        statement.executeUpdate();
        statement.close();
    } // end try
    catch (Exception e) {
        System.out.println("ERROR: updateStudentEmail");
    } // end catch
} // end updateStudentEmail

/*
Delete the record of a student

in: student_id: student id

Returns: --
*/
public void deleteStudent(int student_id) {
    try {
        // Create the prepared statement
        PreparedStatement statement = connection.prepareStatement(
                "DELETE FROM students WHERE student_id = ?"
        );

        // prepare student id
        statement.setInt(1, student_id);

        // Delete the record of the student
        statement.executeUpdate();
        statement.close();
    } // end try
    catch (Exception e) {
        System.out.println("ERROR: deleteStudent");
    } // end catch
} // end deleteStudent

