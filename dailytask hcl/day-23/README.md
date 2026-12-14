# Day 23 – AI-Assisted Java Streams and SQL Reports

## Objective

Use GitHub Copilot to generate three Java Stream pipelines and three PostgreSQL reports from written requirements. Verify all solutions using a known test dataset, record errors and document corrections.

## Technologies Used

- Java 17
- Java Streams API
- Lambda Expressions
- Collectors
- PostgreSQL
- GitHub Copilot
- VS Code

## Project Structure

- Employee.java – Employee model.
- EmployeeStreamLab.java – Three Java Stream pipelines.
- requirements.md – Written task requirements.
- test-cases.md – Test dataset and expected results.
- sql/setup.sql – Database table and test data.
- sql/reports.sql – Three SQL reports.
- error-log.md – Copilot errors and corrections.
- output.txt – Execution results.

## Java Stream Implementations

1. Filter active employees using filter().
2. Calculate department-wise average salary using groupingBy() and averagingDouble().
3. Find the top three highest-paid employees using sorted() and limit().

## SQL Reports

1. Department-wise employee statistics using COUNT(), AVG() and GROUP BY.
2. Top three highest-paid employees using ORDER BY and LIMIT.
3. Active employee salary report using WHERE, COUNT(), SUM() and GROUP BY.

## Test Dataset

- Total employees: 10.
- Departments: IT, HR and Finance.
- Active employees: 8.
- Inactive employees: 2.

## Testing Results

All three Java Stream pipelines and all three SQL reports were executed and verified against manually calculated expected results.

Java:
- Active employees: 8.
- IT average salary: 68750.
- HR average salary: 55000.
- Finance average salary: 60000.
- Top three: Divya, Rahul and Ravi.

SQL:
- All department employee counts matched.
- All average salaries matched.
- All top three employees matched.
- All active employee counts and total salaries matched.

## Copilot Error Handling

Copilot initially generated a duplicate Employee class. It was removed and the existing Employee.java was reused.

No SQL errors were identified during review and testing.

## Conclusion

Successfully completed three Java Stream pipelines and three SQL reports using AI-assisted code generation, manual review and test-driven verification.