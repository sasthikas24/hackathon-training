# Assignment 5 — SQL and Database

## 1. Database Normalization

Normalization is the process of organizing database tables to reduce data duplication and maintain data consistency.

### First Normal Form (1NF)
- Each column contains a single atomic value.
- Each record is unique.
- No repeating groups are present.

### Second Normal Form (2NF)
- The database satisfies 1NF.
- Every non-key attribute depends on the entire primary key.
- Student, Course, and Enrollment information is separated into appropriate tables.

### Third Normal Form (3NF)
- The database satisfies 2NF.
- Non-key attributes depend only on the primary key.
- Student details are stored in Student, course details in Course, and enrollment details in Enrollment.

### Benefits of Normalization
- Reduces duplicate data.
- Improves data consistency.
- Makes database maintenance easier.
- Avoids unnecessary update, insertion, and deletion anomalies.

## 2. Primary Keys and Foreign Keys

- Student uses `student_id` as its primary key.
- Course uses `course_id` as its primary key.
- Enrollment uses `enrollment_id` as its primary key.
- Enrollment contains `student_id` and `course_id` as foreign keys.

The foreign keys maintain referential integrity between the tables.

## 3. Database Joins

### INNER JOIN
Returns only records that have matching values in the joined tables.

### LEFT JOIN
Returns all records from the left table and matching records from the right table. If no matching record exists, NULL is returned.

## 4. Aggregate Functions

- COUNT() counts records.
- AVG() calculates the average value.
- GROUP BY groups records based on a column.
- HAVING filters grouped results based on a condition.

## 5. Transaction Management

A transaction is a group of database operations treated as one logical unit.

### COMMIT
COMMIT permanently saves the changes made during a transaction.

In this assignment, ₹1000 was transferred from Arun's account to Priya's account. COMMIT saved the updated balances.

### ROLLBACK
ROLLBACK cancels the changes made during the current transaction.

In this assignment, another ₹500 transfer was attempted but cancelled using ROLLBACK. The account balances remained unchanged.

### Conclusion
Transactions help maintain data consistency and reliability. COMMIT saves successful operations, while ROLLBACK reverses uncommitted changes.