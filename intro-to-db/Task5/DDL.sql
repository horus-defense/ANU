CREATE DATABASE Registeration;
USE Registeration;
CREATE TABLE department (
 dept_id INT NOT NULL PRIMARY KEY,
 dept_name VARCHAR(225) NOT NULL
);
CREATE TABLE student (
 student_id INT NOT NULL PRIMARY KEY,
 student_name VARCHAR(225) NOT NULL,
 major VARCHAR(225) NOT NULL,
 `level` VARCHAR(10) NOT NULL,
 age INT
);
CREATE TABLE professor (
 prof_id INT NOT NULL PRIMARY KEY,
 prof_name VARCHAR(225) NOT NULL,
 dept_id INT NOT NULL,
 FOREIGN KEY (dept_id) REFERENCES department(dept_id)
);
CREATE TABLE course (
 course_code VARCHAR(20) NOT NULL PRIMARY KEY,
 `name` VARCHAR(225) NOT NULL
);
CREATE TABLE semester_course (
 course_code VARCHAR(20) NOT NULL,
 `quarter` VARCHAR(225) NOT NULL,
 `year` YEAR NOT NULL,
 prof_id INT NOT NULL,
 PRIMARY KEY (course_code, `quarter`, `year`),
 FOREIGN KEY (course_code) REFERENCES course(course_code),
 FOREIGN KEY (prof_id) REFERENCES professor(prof_id)
);
CREATE TABLE enrolled (
 student_id INT NOT NULL,
 course_code VARCHAR(20) NOT NULL,
 `quarter` VARCHAR(225) NOT NULL,
 `year` YEAR NOT NULL,
 enrolled_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
 PRIMARY KEY (student_id, course_code, `quarter`, `year`),
 FOREIGN KEY (student_id) REFERENCES student(student_id),
 FOREIGN KEY (course_code, `quarter`, `year`) REFERENCES semester_course(course_code, `quarter`, `year`)
);
