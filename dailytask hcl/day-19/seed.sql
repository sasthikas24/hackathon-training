
USE company_db;

-- Insert departments
INSERT INTO departments (department_name, location) VALUES
('IT', 'Chennai'),
('HR', 'Bangalore'),
('Finance', 'Mumbai'),
('Marketing', 'Hyderabad'),
('Sales', 'Pune'),
('Operations', 'Coimbatore');

-- Insert 30 employees
INSERT INTO employees
(first_name, last_name, email, salary, hire_date, department_id, is_active)
VALUES
('Arun', 'Kumar', 'arun@gmail.com', 65000, '2022-01-15', 1, TRUE),
('Anitha', 'Ravi', 'anitha@gmail.com', 55000, '2021-03-20', 2, TRUE),
('Ajay', 'Sharma', 'ajay@gmail.com', 75000, '2020-06-10', 1, TRUE),
('Priya', 'Devi', 'priya@gmail.com', 48000, '2023-02-12', 3, TRUE),
('Rahul', 'Verma', 'rahul@gmail.com', 60000, '2022-07-18', 4, TRUE),
('Amit', 'Patel', 'amit@gmail.com', 82000, '2019-11-25', 1, TRUE),
('Sneha', 'Reddy', 'sneha@gmail.com', 52000, '2023-04-05', 2, TRUE),
('Karthik', 'Raj', 'karthik@gmail.com', 45000, '2021-08-14', 5, TRUE),
('Divya', 'Mohan', 'divya@gmail.com', 70000, '2020-09-30', 3, TRUE),
('Anand', 'Kumar', 'anand@gmail.com', 58000, '2022-12-01', 1, TRUE),
('Meena', 'Suresh', 'meena@gmail.com', 62000, '2021-05-17', 4, TRUE),
('Vijay', 'Kumar', 'vijay@gmail.com', 90000, '2018-03-22', 1, TRUE),
('Asha', 'Nair', 'asha@gmail.com', 47000, '2023-06-19', 2, TRUE),
('Rohit', 'Singh', 'rohit@gmail.com', 53000, '2022-02-28', 5, TRUE),
('Lakshmi', 'Devi', 'lakshmi@gmail.com', 68000, '2020-01-10', 6, TRUE),
('Abdul', 'Rahman', 'abdul@gmail.com', 76000, '2019-07-15', 1, TRUE),
('Pooja', 'Gupta', 'pooja@gmail.com', 49000, '2023-08-21', 2, TRUE),
('Suresh', 'Babu', 'suresh@gmail.com', 57000, '2021-10-11', 3, TRUE),
('Akash', 'Mehta', 'akash@gmail.com', 85000, '2018-12-05', 1, TRUE),
('Nisha', 'Paul', 'nisha@gmail.com', 51000, '2022-05-09', 4, TRUE),
('Deepak', 'Joshi', 'deepak@gmail.com', 64000, '2020-04-16', 5, TRUE),
('Anjali', 'Menon', 'anjali@gmail.com', 59000, '2021-09-23', 2, TRUE),
('Manoj', 'Das', 'manoj@gmail.com', 72000, '2019-02-14', 6, TRUE),
('Swathi', 'Rao', 'swathi@gmail.com', 46000, '2023-01-08', 3, TRUE),
('Aditya', 'Kapoor', 'aditya@gmail.com', 88000, '2018-08-27', 1, TRUE),
('Ramesh', 'Pillai', 'ramesh@gmail.com', 54000, '2022-11-13', 5, TRUE),
('Kavya', 'Iyer', 'kavya@gmail.com', 61000, '2021-06-02', 4, TRUE),
('Arjun', 'Nair', 'arjun@gmail.com', 79000, '2019-09-19', 1, TRUE),
('Neha', 'Shah', 'neha@gmail.com', 50000, '2023-03-25', 2, TRUE),
('Varun', 'Krishnan', 'varun@gmail.com', 67000, '2020-12-17', 6, TRUE);

-- Verify inserted records
SELECT COUNT(*) AS total_departments FROM departments;
SELECT COUNT(*) AS total_employees FROM employees;
