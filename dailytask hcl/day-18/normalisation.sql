
-- Day 18: Relational Database Normalisation
-- Final database design in Third Normal Form (3NF)

CREATE DATABASE college_db;

USE college_db;

-- 1. Students table
CREATE TABLE Students (
    student_id VARCHAR(10) PRIMARY KEY,
    student_name VARCHAR(100) NOT NULL,
    student_email VARCHAR(100) UNIQUE NOT NULL
);

-- 2. Faculty table
CREATE TABLE Faculty (
    faculty_id VARCHAR(10) PRIMARY KEY,
    faculty_name VARCHAR(100) NOT NULL
);

-- 3. Courses table
CREATE TABLE Courses (
    course_id VARCHAR(10) PRIMARY KEY,
    course_name VARCHAR(100) NOT NULL,
    faculty_id VARCHAR(10) NOT NULL,
    fee DECIMAL(10,2) NOT NULL,
    FOREIGN KEY (faculty_id) REFERENCES Faculty(faculty_id)
);

-- 4. Registrations table
CREATE TABLE Registrations (
    student_id VARCHAR(10),
    course_id VARCHAR(10),
    semester INT NOT NULL,
    PRIMARY KEY (student_id, course_id),
    FOREIGN KEY (student_id) REFERENCES Students(student_id),
    FOREIGN KEY (course_id) REFERENCES Courses(course_id)
);

-- Insert faculty records
INSERT INTO Faculty VALUES
('F01', 'Kumar'),
('F02', 'Ravi'),
('F03', 'Meena');

-- Insert student records
INSERT INTO Students VALUES
('S101', 'Arun', 'arun@mail.com'),
('S102', 'Priya', 'priya@mail.com'),
('S103', 'Rahul', 'rahul@mail.com');

-- Insert course records
INSERT INTO Courses VALUES
('C101', 'Java', 'F01', 5000),
('C102', 'Python', 'F02', 4500),
('C103', 'SQL', 'F03', 4000);

-- Insert registration records
INSERT INTO Registrations VALUES
('S101', 'C101', 1),
('S101', 'C102', 1),
('S102', 'C101', 1),
('S103', 'C103', 2);

-- Display registration details using JOIN
SELECT
    s.student_id,
    s.student_name,
    c.course_name,
    f.faculty_name,
    c.fee,
    r.semester
FROM Registrations r
JOIN Students s ON r.student_id = s.student_id
JOIN Courses c ON r.course_id = c.course_id
JOIN Faculty f ON c.faculty_id = f.faculty_id;
