USE Registeration;

-- Question 1
SELECT DISTINCT student_name FROM student
JOIN enrolled ON student.student_id = enrolled.student_id
JOIN semester_course ON enrolled.course_code = semester_course.course_code
AND enrolled.`year` = semester_course.`year`
AND enrolled.`quarter` = semester_course.`quarter`
WHERE prof_id = 1 AND `level` = 'SR';

-- Question 2
SELECT MAX(age) AS oldest_Age FROM student
LEFT JOIN enrolled ON enrolled.student_id = student.student_id
LEFT JOIN semester_course ON enrolled.course_code = semester_course.course_code
AND enrolled.`quarter` = semester_course.`quarter`
AND enrolled.`year` = semester_course.`year`
LEFT JOIN professor ON professor.prof_id = semester_course.prof_id
WHERE prof_name = 'Michael Miller' OR student.major = 'History';

-- Question 3
SELECT professor.prof_name FROM professor
LEFT JOIN semester_course ON professor.prof_id = semester_course.prof_id
LEFT JOIN enrolled ON enrolled.course_code = semester_course.course_code
AND enrolled.`quarter` = semester_course.`quarter`
AND enrolled.`year` = semester_course.`year`
GROUP BY professor.prof_id, professor.prof_name
HAVING COUNT(enrolled.student_id) < 5;

-- Question 5
SELECT course.course_code FROM course
LEFT JOIN semester_course ON semester_course.course_code = course.course_code
WHERE semester_course.course_code IS NULL
UNION
SELECT DISTINCT course_code FROM semester_course
JOIN professor ON semester_course.prof_id = professor.prof_id
JOIN department ON professor.dept_id = department.dept_id
WHERE department.dept_name = 'Computer Science';

-- Question 6
SELECT course.`name`, course.course_code, professor.prof_name, professor.prof_id
FROM semester_course
JOIN course ON course.course_code = semester_course.course_code
JOIN professor ON professor.prof_id = semester_course.prof_id
GROUP BY course.course_code, course.`name`, professor.prof_id, professor.prof_name
HAVING COUNT(*) >= 2;
