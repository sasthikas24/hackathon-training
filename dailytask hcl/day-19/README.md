# Day 19 – CRUD Operations

## Objective
Practise CRUD operations and SQL filtering and sorting using a MySQL employees and departments database.

## Database Details
**Database Name:** `company_db`

### Tables
1. departments
2. employees

### Sample Data

| Table | Records |
|---|---:|
| Departments | 6 |
| Employees | 30 |

## SQL Operations Practised

- CREATE DATABASE and CREATE TABLE
- INSERT single and multiple records
- SELECT records
- UPDATE records using WHERE
- DELETE records using WHERE
- WHERE conditions
- IN and BETWEEN
- LIKE and IS NULL
- ORDER BY and LIMIT
- DDL vs DML
- MySQL data types and constraints

## Practical Queries

Completed 12 SQL filtering and sorting exercises:

1. Find employees earning more than 60,000.
2. Find employees earning between 50,000 and 70,000.
3. Find employees whose names start with A.
4. Find employees belonging to departments 1, 3 and 5.
5. Find employees hired between 2020 and 2022.
6. Display active employees.
7. Display the top 5 highest-paid employees.
8. Sort employees alphabetically by first name.
9. Calculate employee count in each department.
10. Find employees with Gmail addresses.
11. Find IT employees earning at least 70,000.
12. Find employees without an assigned department.

## Transaction Practice

Practised safe database modifications using:

- `START TRANSACTION`
- `UPDATE`
- `DELETE`
- `ROLLBACK`
- `COMMIT`

Verified that ROLLBACK restores the original salary and deleted employee record.

## Files

- `schema.sql` – Creates the database and tables.
- `seed.sql` – Inserts 6 departments and 30 employees.
- `queries.sql` – Contains 12 filtering and sorting queries and transaction examples.
- `output.txt` – Contains SQL execution results.

## Execution

Run the SQL scripts in MySQL in this order:

```sql
SOURCE C:/path/to/day-19/schema.sql;
SOURCE C:/path/to/day-19/seed.sql;
SOURCE C:/path/to/day-19/queries.sql;
```

## Result

Successfully created the company database, inserted 30 employee records, completed 12 SQL queries and practised safe UPDATE and DELETE operations using transactions.