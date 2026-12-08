USE Registeration;
INSERT INTO department (dept_id, dept_name) VALUES
(1, 'Computer Science'), (2, 'History'), (3, 'Mathematics');
INSERT INTO student (student_id, student_name, major, `level`, age) VALUES
(1, 'Mahmoud Ahmed', 'Computer Science', 'SR', 22),
(2, 'Mohamed Ali', 'History', 'JR', 21),
(3, 'Mostafa Hassan', 'Computer Science', 'SR', 23),
(4, 'Mariam Adel', 'Mathematics', 'SO', 20),
(5, 'Ahmed Ibrahim', 'History', 'SR', 24),
(6, 'Omar Khaled', 'Computer Science', 'FR', 19);
INSERT INTO professor (prof_id, prof_name, dept_id) VALUES
(1, 'Ahmed Hassan', 1), (2, 'Mohamed Adel', 1),
(3, 'Michael Miller', 2), (4, 'Mostafa Ibrahim', 3);
INSERT INTO course (course_code, `name`) VALUES
('CS101', 'Introduction to Programming'),
('CS102', 'Database Systems'), ('CS103', 'Data Structures'),
('HS101', 'Modern History'), ('MA101', 'Discrete Mathematics'),
('CS104', 'Cyber Security');
INSERT INTO semester_course (course_code, `quarter`, `year`, prof_id) VALUES
('CS101', 'Fall', 2025, 1), ('CS101', 'Fall', 2026, 1),
('CS102', 'Fall', 2026, 2), ('CS103', 'Fall', 2026, 2),
('HS101', 'Fall', 2026, 3), ('MA101', 'Fall', 2026, 4);
INSERT INTO enrolled (student_id, course_code, `quarter`, `year`) VALUES
(1, 'CS101', 'Fall', 2025), (1, 'CS101', 'Fall', 2026),
(3, 'CS101', 'Fall', 2026), (4, 'CS101', 'Fall', 2026),
(6, 'CS101', 'Fall', 2026), (1, 'CS102', 'Fall', 2026),
(1, 'CS103', 'Fall', 2026), (3, 'CS102', 'Fall', 2026),
(2, 'HS101', 'Fall', 2026), (4, 'HS101', 'Fall', 2026),
(4, 'MA101', 'Fall', 2026);
