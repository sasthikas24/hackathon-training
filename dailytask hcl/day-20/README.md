# Day 20 – SQL Reporting Queries

## Objective
Practise advanced SQL reporting using an e-commerce sample database in MySQL.

## Database Tables
1. customers
2. orders
3. order_items
4. products
5. categories
6. suppliers
7. employees

## Sample Data
| Table | Records |
|---|---:|
| Categories | 5 |
| Suppliers | 5 |
| Products | 12 |
| Customers | 10 |
| Orders | 12 |
| Order Items | 24 |
| Employees | 7 |

## Reporting Questions

Completed 10 reporting queries:

1. Find customers who have never placed orders using LEFT JOIN and IS NULL.
2. Calculate total revenue per category using JOIN and GROUP BY.
3. Find categories with average order value above ₹10,000 using HAVING.
4. Display employee and manager names using SELF JOIN.
5. Combine products and suppliers using UNION.
6. Find total orders placed by each customer.
7. Find the top 5 best-selling products.
8. Find customers who spent more than ₹50,000.
9. Calculate monthly sales revenue.
10. Find products that have never been ordered.

## SQL Concepts Practised
- INNER JOIN and LEFT JOIN
- SELF JOIN
- UNION
- GROUP BY and HAVING
- Aggregate functions: SUM(), COUNT(), AVG()
- ORDER BY and LIMIT
- IS NULL
- DATE_FORMAT()

## Files
- `schema.sql` – Creates the database and tables.
- `seed.sql` – Inserts sample e-commerce records.
- `queries.sql` – Contains all 10 reporting queries.
- `output.txt` – Stores SQL execution results.

## Execution

Run the scripts in MySQL in this order:

```sql
SOURCE C:/path/to/day-20/schema.sql;
SOURCE C:/path/to/day-20/seed.sql;
SOURCE C:/path/to/day-20/queries.sql;
```

## Result
Created an e-commerce sample database and practised 10 SQL reporting queries using joins, grouping, filtering and aggregate functions.