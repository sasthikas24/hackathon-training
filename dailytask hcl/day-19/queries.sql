
USE company_db;

-- Q1. Display all employees earning more than 60000.
SELECT * FROM employees
WHERE salary > 60000;

-- Q2. Find employees earning between 50000 and 70000.
SELECT * FROM employees
WHERE salary BETWEEN 50000 AND 70000;

-- Q3. Find employees whose first name starts with A.
SELECT * FROM employees
WHERE first_name LIKE 'A%';

-- Q4. Find employees belonging to departments 1, 3 and 5.
SELECT * FROM employees
WHERE department_id IN (1, 3, 5);

-- Q5. Find employees hired between 2020 and 2022.
SELECT * FROM employees
WHERE hire_date BETWEEN '2020-01-01' AND '2022-12-31';

-- Q6. Display all active employees.
SELECT * FROM employees
WHERE is_active = TRUE;

-- Q7. Display the top 5 highest-paid employees.
SELECT * FROM employees
ORDER BY salary DESC
LIMIT 5;

-- Q8. Display employees sorted alphabetically by first name.
SELECT * FROM employees
ORDER BY first_name ASC;

-- Q9. Display department names and their employee counts.
SELECT d.department_name, COUNT(e.employee_id) AS employee_count
FROM departments d
LEFT JOIN employees e
ON d.department_id = e.department_id
GROUP BY d.department_id, d.department_name
ORDER BY employee_count DESC;

-- Q10. Find employees whose email contains gmail.
SELECT * FROM employees
WHERE email LIKE '%gmail%';

-- Q11. Find IT department employees earning at least 70000.
SELECT e.first_name, e.last_name, e.salary, d.department_name
FROM employees e
JOIN departments d
ON e.department_id = d.department_id
WHERE d.department_name = 'IT'
AND e.salary >= 70000
ORDER BY e.salary DESC;

-- Q12. Find employees who are not assigned to any department.
SELECT * FROM employees
WHERE department_id IS NULL;


-- TRANSACTION 1: Safe UPDATE

START TRANSACTION;

-- Increase salary of employee 1
UPDATE employees
SET salary = salary + 5000
WHERE employee_id = 1;

-- Verify the change
SELECT employee_id, first_name, salary
FROM employees
WHERE employee_id = 1;

-- Undo the change for practice
ROLLBACK;

-- Verify rollback
SELECT employee_id, first_name, salary
FROM employees
WHERE employee_id = 1;


-- TRANSACTION 2: Safe DELETE

START TRANSACTION;

-- Delete employee 30 temporarily
DELETE FROM employees
WHERE employee_id = 30;

-- Verify deletion
SELECT * FROM employees
WHERE employee_id = 30;

-- Undo deletion
ROLLBACK;

-- Verify employee is restored
SELECT * FROM employees
WHERE employee_id = 30;


-- Final employee count
SELECT COUNT(*) AS total_employees
FROM employees;
