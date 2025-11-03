-- COMP 3005 Assignment 3
-- Natalia Fomenko, 100909652
-- A3_App Database Application - Students table 

-- drop table if exists
drop table if exists students;

-- create table students
create table students
	(student_id		serial,
	 first_name		text not null,
	 last_name		text not null,
	 email			text not null unique,
	 enrollment_date date,
	 primary key (student_id)
	);

