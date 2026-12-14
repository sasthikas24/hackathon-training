
-- Day 23: Employee Management System

CREATE TABLE employee (
    id INT PRIMARY KEY,
    name VARCHAR(50) NOT NULL,
    department VARCHAR(50) NOT NULL,
    salary NUMERIC(10,2) NOT NULL,
    active BOOLEAN NOT NULL
);

-- Insert 10 test employees

INSERT INTO employee VALUES
(1, 'Arun', 'IT', 60000, TRUE),
(2, 'Priya', 'HR', 45000, TRUE),
(3, 'Rahul', 'IT', 75000, TRUE),
(4, 'Sneha', 'Finance', 55000, FALSE),
(5, 'Karthik', 'HR', 50000, TRUE),
(6, 'Divya', 'IT', 90000, TRUE),
(7, 'Manoj', 'Finance', 65000, TRUE),
(8, 'Anu', 'IT', 50000, FALSE),
(9, 'Ravi', 'HR', 70000, TRUE),
(10, 'Meena', 'Finance', 60000, TRUE);

-- Verify inserted records
SELECT * FROM employee ORDER BY id;
