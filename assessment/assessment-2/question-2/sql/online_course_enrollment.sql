
-- ============================================================
-- ASSESSMENT 1 - QUESTION 2
-- Online Course Enrollment and Analytics Management System
-- Database: PostgreSQL
-- ============================================================

-- Remove old objects so this script can be executed again.
DROP VIEW IF EXISTS enrollment_payment_view;

DROP TABLE IF EXISTS payment CASCADE;
DROP TABLE IF EXISTS enrollment CASCADE;
DROP TABLE IF EXISTS course CASCADE;
DROP TABLE IF EXISTS student CASCADE;


-- ============================================================
-- TASK 1: CREATE TABLES WITH CONSTRAINTS
-- ============================================================

CREATE TABLE student (
    student_id INT PRIMARY KEY,
    student_name VARCHAR(100) NOT NULL,
    department VARCHAR(50) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    admission_date DATE NOT NULL,

    CONSTRAINT chk_student_name
        CHECK (TRIM(student_name) <> ''),

    CONSTRAINT chk_department
        CHECK (TRIM(department) <> '')
);


CREATE TABLE course (
    course_id INT PRIMARY KEY,
    course_name VARCHAR(100) NOT NULL,
    category VARCHAR(50) NOT NULL,
    course_fee DECIMAL(10,2) NOT NULL,

    CONSTRAINT chk_course_fee
        CHECK (course_fee >= 0),

    CONSTRAINT chk_course_name
        CHECK (TRIM(course_name) <> '')
);


CREATE TABLE enrollment (
    enrollment_id INT PRIMARY KEY,
    student_id INT NOT NULL,
    course_id INT NOT NULL,
    enrollment_date DATE NOT NULL,
    status VARCHAR(20) NOT NULL,

    CONSTRAINT fk_enrollment_student
        FOREIGN KEY (student_id)
        REFERENCES student(student_id),

    CONSTRAINT fk_enrollment_course
        FOREIGN KEY (course_id)
        REFERENCES course(course_id),

    CONSTRAINT chk_enrollment_status
        CHECK (status IN ('ENROLLED', 'COMPLETED', 'CANCELLED')),

    CONSTRAINT uq_student_course
        UNIQUE (student_id, course_id)
);


CREATE TABLE payment (
    payment_id INT PRIMARY KEY,
    enrollment_id INT NOT NULL,
    amount DECIMAL(10,2) NOT NULL,
    payment_date DATE NOT NULL,
    payment_status VARCHAR(20) NOT NULL,

    CONSTRAINT fk_payment_enrollment
        FOREIGN KEY (enrollment_id)
        REFERENCES enrollment(enrollment_id),

    CONSTRAINT chk_payment_amount
        CHECK (amount >= 0),

    CONSTRAINT chk_payment_status
        CHECK (payment_status IN ('SUCCESS', 'PENDING', 'FAILED'))
);


-- ============================================================
-- TASK 2: INSERT SAMPLE RECORDS
-- 10 students, 5 courses, 15 enrollments, 15 payments
-- ============================================================

INSERT INTO student
    (student_id, student_name, department, email, admission_date)
VALUES
    (101, 'Arun',    'CSE',   'arun@gmail.com',    '2025-06-10'),
    (102, 'Priya',   'CSE',   'priya@gmail.com',   '2025-06-12'),
    (103, 'Rahul',   'ECE',   'rahul@gmail.com',   '2025-06-15'),
    (104, 'Sneha',   'ECE',   'sneha@gmail.com',   '2025-06-18'),
    (105, 'Karthik', 'IT',    'karthik@gmail.com', '2025-06-20'),
    (106, 'Divya',   'IT',    'divya@gmail.com',   '2025-06-22'),
    (107, 'Vikram',  'MECH',  'vikram@gmail.com',  '2025-06-25'),
    (108, 'Anjali',  'CSE',   'anjali@gmail.com',  '2025-06-27'),
    (109, 'Rohit',   'MECH',  'rohit@gmail.com',   '2025-06-29'),
    (110, 'Meena',   'CIVIL', 'meena@gmail.com',   '2025-07-01');


INSERT INTO course
    (course_id, course_name, category, course_fee)
VALUES
    (201, 'SQL Fundamentals',       'Database',       12000.00),
    (202, 'Java Programming',      'Programming',    18000.00),
    (203, 'Web Development',       'Development',     4500.00),
    (204, 'Cloud Computing',       'Cloud',           20000.00),
    (205, 'Data Science Basics',   'Data Science',    15000.00);


INSERT INTO enrollment
    (enrollment_id, student_id, course_id, enrollment_date, status)
VALUES
    (301, 101, 201, '2026-01-05', 'COMPLETED'),
    (302, 102, 201, '2026-01-06', 'ENROLLED'),
    (303, 103, 201, '2026-01-07', 'COMPLETED'),
    (304, 104, 201, '2026-01-08', 'ENROLLED'),

    (305, 101, 202, '2026-01-10', 'ENROLLED'),
    (306, 105, 202, '2026-01-11', 'ENROLLED'),
    (307, 106, 202, '2026-01-12', 'COMPLETED'),
    (308, 107, 202, '2026-01-13', 'ENROLLED'),

    (309, 102, 203, '2026-01-15', 'COMPLETED'),
    (310, 108, 203, '2026-01-16', 'ENROLLED'),
    (311, 109, 203, '2026-01-17', 'ENROLLED'),

    (312, 103, 204, '2026-01-20', 'ENROLLED'),
    (313, 107, 204, '2026-01-21', 'ENROLLED'),

    (314, 104, 205, '2026-01-25', 'COMPLETED'),
    (315, 105, 205, '2026-01-26', 'ENROLLED');


INSERT INTO payment
    (payment_id, enrollment_id, amount, payment_date, payment_status)
VALUES
    (401, 301, 12000.00, '2026-01-05', 'SUCCESS'),
    (402, 302, 12000.00, '2026-01-06', 'SUCCESS'),
    (403, 303, 12000.00, '2026-01-07', 'SUCCESS'),
    (404, 304, 12000.00, '2026-01-08', 'SUCCESS'),

    (405, 305, 18000.00, '2026-01-10', 'SUCCESS'),
    (406, 306,  5000.00, '2026-01-11', 'PENDING'),
    (407, 307, 18000.00, '2026-01-12', 'SUCCESS'),
    (408, 308,  3000.00, '2026-01-13', 'PENDING'),

    (409, 309,  4500.00, '2026-01-15', 'SUCCESS'),
    (410, 310,  4500.00, '2026-01-16', 'SUCCESS'),
    (411, 311,     0.00, '2026-01-17', 'FAILED'),

    (412, 312, 20000.00, '2026-01-20', 'SUCCESS'),
    (413, 313,  8000.00, '2026-01-21', 'PENDING'),

    (414, 314, 15000.00, '2026-01-25', 'SUCCESS'),
    (415, 315,     0.00, '2026-01-26', 'FAILED');


-- Verify inserted record counts.
SELECT 'Students' AS table_name, COUNT(*) AS total_records FROM student
UNION ALL
SELECT 'Courses', COUNT(*) FROM course
UNION ALL
SELECT 'Enrollments', COUNT(*) FROM enrollment
UNION ALL
SELECT 'Payments', COUNT(*) FROM payment;


-- ============================================================
-- TASK 3: STUDENTS FROM A PARTICULAR DEPARTMENT (WHERE)
-- ============================================================

SELECT *
FROM student
WHERE department = 'CSE'
ORDER BY student_id;


-- ============================================================
-- TASK 4: COURSES WITH FEES BETWEEN 5000 AND 20000
-- ============================================================

SELECT course_id, course_name, category, course_fee
FROM course
WHERE course_fee BETWEEN 5000 AND 20000
ORDER BY course_fee;


-- ============================================================
-- TASK 5: STUDENTS ENROLLED IN MULTIPLE COURSES (INNER JOIN)
-- ============================================================

SELECT
    s.student_id,
    s.student_name,
    COUNT(e.course_id) AS total_courses,
    STRING_AGG(c.course_name, ', ' ORDER BY c.course_name)
        AS enrolled_courses
FROM student s
INNER JOIN enrollment e
    ON s.student_id = e.student_id
INNER JOIN course c
    ON e.course_id = c.course_id
GROUP BY s.student_id, s.student_name
HAVING COUNT(e.course_id) > 1
ORDER BY s.student_id;


-- ============================================================
-- TASK 6: ALL STUDENTS INCLUDING THOSE WITHOUT ENROLLMENTS
-- LEFT JOIN
-- ============================================================

SELECT
    s.student_id,
    s.student_name,
    s.department,
    c.course_name,
    e.enrollment_date
FROM student s
LEFT JOIN enrollment e
    ON s.student_id = e.student_id
LEFT JOIN course c
    ON e.course_id = c.course_id
ORDER BY s.student_id, c.course_name;


-- ============================================================
-- TASK 7: COURSE-WISE ENROLLMENT REPORT (GROUP BY, COUNT)
-- ============================================================

SELECT
    c.course_id,
    c.course_name,
    COUNT(e.enrollment_id) AS total_enrollments
FROM course c
LEFT JOIN enrollment e
    ON c.course_id = e.course_id
GROUP BY c.course_id, c.course_name
ORDER BY total_enrollments DESC, c.course_name;


-- ============================================================
-- TASK 8: COURSES HAVING MORE THAN THREE ENROLLMENTS
-- HAVING
-- ============================================================

SELECT
    c.course_id,
    c.course_name,
    COUNT(e.enrollment_id) AS total_enrollments
FROM course c
INNER JOIN enrollment e
    ON c.course_id = e.course_id
GROUP BY c.course_id, c.course_name
HAVING COUNT(e.enrollment_id) > 3
ORDER BY total_enrollments DESC;


-- ============================================================
-- TASK 9: TOTAL REVENUE FROM SUCCESSFUL PAYMENTS (SUM)
-- ============================================================

SELECT
    SUM(amount) AS total_revenue_collected
FROM payment
WHERE payment_status = 'SUCCESS';


-- ============================================================
-- TASK 10: CREATE VIEW FOR ENROLLMENT AND PAYMENT DETAILS
-- ============================================================

CREATE OR REPLACE VIEW enrollment_payment_view AS
SELECT
    s.student_name,
    c.course_name,
    e.enrollment_date,
    p.payment_status
FROM student s
INNER JOIN enrollment e
    ON s.student_id = e.student_id
INNER JOIN course c
    ON e.course_id = c.course_id
LEFT JOIN payment p
    ON e.enrollment_id = p.enrollment_id;


-- Display the view.
SELECT *
FROM enrollment_payment_view
ORDER BY student_name, course_name;


-- ============================================================
-- TASK 11: INDEX FOR STUDENT ENROLLMENT SEARCH
-- ============================================================

CREATE INDEX idx_enrollment_student_id
ON enrollment(student_id);


-- Verify index creation.
SELECT
    indexname,
    indexdef
FROM pg_indexes
WHERE tablename = 'enrollment'
ORDER BY indexname;


-- ============================================================
-- TASK 12: TRANSACTION DEMONSTRATION (COMMIT AND ROLLBACK)
-- Use a temporary table so the demonstration does not change
-- the actual student, course, enrollment, or payment records.
-- ============================================================

CREATE TEMPORARY TABLE transaction_demo (
    demo_id INT PRIMARY KEY,
    description VARCHAR(100)
);


-- COMMIT demonstration.
BEGIN;

INSERT INTO transaction_demo (demo_id, description)
VALUES (1, 'This record is permanently committed for this session');

COMMIT;

SELECT 'After COMMIT' AS transaction_result, *
FROM transaction_demo;


-- ROLLBACK demonstration.
BEGIN;

INSERT INTO transaction_demo (demo_id, description)
VALUES (2, 'This record should be rolled back');

ROLLBACK;

SELECT 'After ROLLBACK' AS transaction_result, *
FROM transaction_demo;


-- ============================================================
-- TASK 13: STUDENTS WHO HAVE NOT COMPLETED PAYMENT
-- ============================================================

SELECT
    s.student_id,
    s.student_name,
    c.course_name,
    e.enrollment_date,
    p.amount,
    p.payment_status
FROM student s
INNER JOIN enrollment e
    ON s.student_id = e.student_id
INNER JOIN course c
    ON e.course_id = c.course_id
LEFT JOIN payment p
    ON e.enrollment_id = p.enrollment_id
WHERE p.payment_status IS NULL
   OR p.payment_status <> 'SUCCESS'
ORDER BY s.student_id, c.course_name;


-- ============================================================
-- FINAL VERIFICATION
-- ============================================================

SELECT 'Final Student Count' AS verification, COUNT(*) AS total
FROM student
UNION ALL
SELECT 'Final Course Count', COUNT(*) FROM course
UNION ALL
SELECT 'Final Enrollment Count', COUNT(*) FROM enrollment
UNION ALL
SELECT 'Final Payment Count', COUNT(*) FROM payment;


