
-- ASSIGNMENT 5: SELECT QUERIES

-- 1. WHERE
SELECT *
FROM Student
WHERE age > 21;

-- 2. IN
SELECT *
FROM Student
WHERE student_id IN (1, 3, 5, 7);

-- 3. BETWEEN
SELECT *
FROM Student
WHERE age BETWEEN 20 AND 22;

-- 4. LIKE: First name starts with A
SELECT *
FROM Student
WHERE first_name LIKE 'A%';

-- 5. LIKE: Course name contains Programming
SELECT *
FROM Course
WHERE course_name LIKE '%Programming%';


-- ASSIGNMENT 5: INNER JOIN

SELECT
    s.student_id,
    s.first_name,
    s.last_name,
    c.course_name,
    e.marks
FROM Student s
INNER JOIN Enrollment e
    ON s.student_id = e.student_id
INNER JOIN Course c
    ON e.course_id = c.course_id
ORDER BY s.student_id;


-- ASSIGNMENT 5: LEFT JOIN

SELECT
    s.student_id,
    s.first_name,
    s.last_name,
    c.course_name
FROM Student s
LEFT JOIN Enrollment e
    ON s.student_id = e.student_id
LEFT JOIN Course c
    ON e.course_id = c.course_id
ORDER BY s.student_id;


-- ASSIGNMENT 5: GROUP BY, HAVING, COUNT, AVG

SELECT
    c.course_name,
    COUNT(e.student_id) AS total_students,
    ROUND(AVG(e.marks), 2) AS average_marks
FROM Course c
INNER JOIN Enrollment e
    ON c.course_id = e.course_id
GROUP BY c.course_id, c.course_name
HAVING AVG(e.marks) > 80
ORDER BY average_marks DESC;
