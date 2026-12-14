# Day 23 – Test Cases and Expected Results

## Test Dataset
Total employees: 10

Departments: IT, HR, Finance

Active employees: 8

Inactive employees: 2

## Java Stream Expected Results

### Pipeline 1 – Active Employees
Expected count: 8

Expected names:
Arun, Priya, Rahul, Karthik, Divya, Manoj, Ravi, Meena

### Pipeline 2 – Department-wise Average Salary

| Department | Average Salary |
|---|---:|
| IT | 68750 |
| HR | 55000 |
| Finance | 60000 |

### Pipeline 3 – Top 3 Highest-Paid Employees

1. Divya – 90000
2. Rahul – 75000
3. Ravi – 70000

## SQL Report Expected Results

### Report 1 – Department Statistics

| Department | Employee Count | Average Salary |
|---|---:|---:|
| IT | 4 | 68750 |
| HR | 3 | 55000 |
| Finance | 3 | 60000 |

### Report 2 – Top 3 Highest-Paid Employees

Divya – 90000  
Rahul – 75000  
Ravi – 70000

### Report 3 – Active Employee Salary by Department

| Department | Active Employees | Total Salary |
|---|---:|---:|
| IT | 3 | 225000 |
| HR | 3 | 165000 |
| Finance | 2 | 125000 |

## Verification
Compare all actual outputs with these expected results.