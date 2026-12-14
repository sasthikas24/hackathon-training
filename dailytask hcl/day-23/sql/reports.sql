-- Report 1: Department-wise employee count and average salary.
SELECT
    department AS department_name,
    COUNT(*) AS employee_count,
    AVG(salary) AS average_salary
FROM employee
GROUP BY department
ORDER BY department ASC;

-- Report 2: The three highest-paid employees, with name as the salary tie-breaker.
SELECT
    id AS employee_id,
    name AS employee_name,
    department AS department_name,
    salary
FROM employee
ORDER BY salary DESC, name ASC
LIMIT 3;

-- Report 3: Active employee count and total salary for each department.
SELECT
    department AS department_name,
    COUNT(*) AS active_employee_count,
    SUM(salary) AS total_active_salary
FROM employee
WHERE active = TRUE
GROUP BY department
ORDER BY department ASC;