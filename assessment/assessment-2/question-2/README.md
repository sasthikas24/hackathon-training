# Assessment 1 – Question 2
## Online Course Enrollment and Analytics Management System

### Objective
Design and implement a relational database using PostgreSQL to manage students, courses, enrollments, and payment records.

### Database Tables
1. **student** – Stores student details and unique email addresses.
2. **course** – Stores course names, categories, and fees.
3. **enrollment** – Connects students with courses using foreign keys.
4. **payment** – Stores enrollment payment amounts and statuses.

### SQL Concepts Implemented
- Primary keys, foreign keys, UNIQUE and CHECK constraints
- INSERT statements
- WHERE and BETWEEN
- INNER JOIN and LEFT JOIN
- GROUP BY, COUNT(), and HAVING
- SUM() for successful payment revenue
- VIEW for enrollment and payment details
- INDEX for student enrollment searches
- Transactions using COMMIT and ROLLBACK
- Query to identify unpaid or incomplete payments

### Sample Data
- 10 students
- 5 courses
- 15 enrollments
- 15 payment records

### Files
- `sql/online_course_enrollment.sql` – Complete SQL implementation.
- `output.txt` – SQL execution output and evidence.

### Database
PostgreSQL database: `assessment_q2`

### How to Execute

```powershell
psql -U postgres -c "CREATE DATABASE assessment_q2;"
psql -U postgres -d assessment_q2 -v ON_ERROR_STOP=1 -f ".\sql\online_course_enrollment.sql"
```

The SQL script creates the tables, inserts sample data, performs the required queries, creates the view and index, and demonstrates transactions.