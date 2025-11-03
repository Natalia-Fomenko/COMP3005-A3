# COMP3005 Assignment 3
Database Interaction with PostgreSQL and Application Programming
Natalia Fomenko, 100909652

The program is written in IntelliJ (Java). 

In a loop - 

The program prints the menu:
(1) Display all records from the students table (getAllStudents)
(2) Insert a new student record into the students table (addStudent)
(3) Update the email address for a student (updateStudentEmail)
(4) Delete the record of a student (deleteStudent)
(0) Exit

Depending on the user choice, the program performs one of these options.

The process repeats until the user enters zero (0).

## Building and Running
First, setup the initial data in pgAdmin 4: 
1. Open pgAdmin 4 and leave it running 
2. In pgAdmin 4, create a new database called A3_App 
3. In A3_App, open the query tool, open and run A3_DDL 
4. In A3_App, open the query tool, open and run A3_DML

Next, perform these steps in Intellij (Java): 
1. In IntelliJ, create a new Maven project called A3_App.
2. Copy Maven (https://jdbc.postgresql.org/download/), 
   and insert it as dependency into your pom.xml file
3. In the java folder, create a new file called A3_App.java 
4. Copy all the code from A3_App.java provided on GitHub 
   and paste it into your A3_App.java 
5. Run A3_App.java (green button at the top).

Link to video: https://youtu.be/mbGPrthc6Dw?si=vdtwOHekGrwPAYIw 

## Credits
- Developed individually by Natalia Fomenko (Student ID 100909652).




