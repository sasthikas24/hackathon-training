# Assignment 5 — SQL and Database

## Overview

This assignment demonstrates relational database design and SQL operations using PostgreSQL.

## Database Design

Three relational tables were created:

1. **Student** — stores student information.
2. **Course** — stores course information.
3. **Enrollment** — connects students and courses and stores marks.

## SQL Concepts Covered

- Primary keys and foreign keys
- Constraints and data integrity
- INSERT and SELECT statements
- WHERE, IN, BETWEEN and LIKE
- INNER JOIN and LEFT JOIN
- GROUP BY and HAVING
- COUNT() and AVG()
- Transaction management using COMMIT and ROLLBACK

## Database Details

- Database: `assignment5_db`
- DBMS: PostgreSQL
- Students: 10
- Courses: 5
- Enrollments: 16

A separate database named `assignment5_test_db` was used for transaction demonstrations.

## Files Included

| File | Description |
|---|---|
| student_course.sql | Main database schema and sample data |
| queries.sql | SELECT, JOIN and aggregate queries |
| transaction_demo.sql | COMMIT and ROLLBACK demonstration |
| schema-diagram.txt | Database relationship diagram |
| query-outputs.txt | Combined SQL query results |
| transaction-output.txt | Transaction execution evidence |
| output.txt | Earlier SELECT query evidence |
| explanation.md | Normalization and transaction explanations |

## How to Execute

Connect to the main database:

```sql
psql -U postgres -d assignment5_db
```

Execute the main SQL script in a fresh database:

```sql
\i student_course.sql
```

Execute the query script:

```sql
\i queries.sql
```

For the transaction demonstration, connect to `assignment5_test_db` and execute:

```sql
\i transaction_demo.sql
```

**Note:** The main database script creates the tables and inserts sample data. Run it only once on a fresh database.

## Conclusion

This assignment demonstrates relational database design, SQL querying, joins, aggregate reporting, normalization, and transaction management using PostgreSQL.