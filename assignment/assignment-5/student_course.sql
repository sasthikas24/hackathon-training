
-- ASSIGNMENT 5: SQL AND DATABASE
-- Step 1: Create Student, Course and Enrollment tables

-- STUDENT TABLE
CREATE TABLE Student (
    student_id INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    first_name VARCHAR(50) NOT NULL,
    last_name VARCHAR(50) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    age INT CHECK (age >= 16)
);

-- COURSE TABLE
CREATE TABLE Course (
    course_id INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    course_name VARCHAR(100) UNIQUE NOT NULL,
    credits INT NOT NULL CHECK (credits BETWEEN 1 AND 6)
);

-- ENROLLMENT TABLE
CREATE TABLE Enrollment (
    enrollment_id INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    student_id INT NOT NULL,
    course_id INT NOT NULL,
    enrollment_date DATE DEFAULT CURRENT_DATE,
    marks NUMERIC(5,2) CHECK (marks BETWEEN 0 AND 100),

    CONSTRAINT fk_student
        FOREIGN KEY (student_id)
        REFERENCES Student(student_id),

    CONSTRAINT fk_course
        FOREIGN KEY (course_id)
        REFERENCES Course(course_id),

    CONSTRAINT unique_student_course
        UNIQUE (student_id, course_id)
);

-- INSERT 10 STUDENTS

INSERT INTO Student (first_name, last_name, email, age)
VALUES
('Arun', 'Kumar', 'arun@gmail.com', 21),
('Priya', 'Sharma', 'priya@gmail.com', 22),
('Rahul', 'Verma', 'rahul@gmail.com', 20),
('Sneha', 'Reddy', 'sneha@gmail.com', 23),
('Karthik', 'Rajan', 'karthik@gmail.com', 21),
('Divya', 'Nair', 'divya@gmail.com', 22),
('Vikram', 'Singh', 'vikram@gmail.com', 24),
('Ananya', 'Das', 'ananya@gmail.com', 20),
('Rohan', 'Mehta', 'rohan@gmail.com', 23),
('Meera', 'Iyer', 'meera@gmail.com', 21);

-- INSERT 5 COURSES

INSERT INTO Course (course_name, credits)
VALUES
('Java Programming', 4),
('Python Programming', 3),
('Database Management', 4),
('Web Development', 3),
('Data Structures', 5);

-- INSERT ENROLLMENT RECORDS

INSERT INTO Enrollment
(student_id, course_id, enrollment_date, marks)
VALUES
(1, 1, '2026-12-01', 85),
(1, 2, '2026-12-02', 90),
(2, 1, '2026-12-01', 78),
(2, 3, '2026-12-03', 88),
(3, 2, '2026-12-02', 92),
(3, 4, '2026-12-04', 75),
(4, 3, '2026-12-03', 95),
(4, 5, '2026-12-05', 89),
(5, 1, '2026-12-01', 67),
(5, 5, '2026-12-05', 80),
(6, 2, '2026-12-02', 86),
(6, 3, '2026-12-03', 91),
(7, 4, '2026-12-04', 72),
(8, 1, '2026-12-01', 94),
(8, 5, '2026-12-05', 87),
(9, 2, '2026-12-02', 79);


-- ==========================================
-- STEP 3: SELECT QUERIES
-- ==========================================

-- 1. WHERE: Find students whose age is greater than 21

SELECT *
FROM Student
WHERE age > 21;


-- 2. IN: Find students with specific IDs

SELECT *
FROM Student
WHERE student_id IN (1, 3, 5, 7);


-- 3. BETWEEN: Find students aged between 20 and 22

SELECT *
FROM Student
WHERE age BETWEEN 20 AND 22;


-- 4. LIKE: Find students whose first name starts with 'A'

SELECT *
FROM Student
WHERE first_name LIKE 'A%';


-- 5. LIKE: Find courses containing the word 'Programming'

SELECT *
FROM Course
WHERE course_name LIKE '%Programming%';


-- ==========================================
-- STEP 4: INNER JOIN AND LEFT JOIN
-- ==========================================

-- 1. INNER JOIN
-- Display students who have enrolled in courses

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


-- 2. LEFT JOIN
-- Display all students, including students
-- who have not enrolled in any course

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


-- ==========================================
-- STEP 5: GROUP BY, HAVING, COUNT AND AVG
-- ==========================================

-- Course-wise student performance report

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


-- ==========================================
-- STEP 6: TRANSACTION DEMONSTRATION
-- Run this section in assignment5_test_db
-- ==========================================

-- Create test bank account table

CREATE TABLE bank_account (
    account_id INT PRIMARY KEY,
    account_holder VARCHAR(50) NOT NULL,
    balance NUMERIC(10,2) NOT NULL CHECK (balance >= 0)
);

-- Insert initial balances

INSERT INTO bank_account
VALUES
(1, 'Arun', 5000.00),
(2, 'Priya', 3000.00);

-- COMMIT TRANSACTION

BEGIN;

UPDATE bank_account
SET balance = balance - 1000
WHERE account_id = 1;

UPDATE bank_account
SET balance = balance + 1000
WHERE account_id = 2;

COMMIT;

-- Verify committed balances

SELECT * FROM bank_account ORDER BY account_id;

-- ROLLBACK TRANSACTION

BEGIN;

UPDATE bank_account
SET balance = balance - 500
WHERE account_id = 1;

UPDATE bank_account
SET balance = balance + 500
WHERE account_id = 2;

ROLLBACK;

-- Verify rolled-back balances

SELECT * FROM bank_account ORDER BY account_id;

