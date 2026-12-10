# Day 21 – Views, Indexing & Constraints

## Objective
Strengthen the `ecommerce_db` database using business-rule constraints, composite indexes, a reporting view, and cascading deletes.

## 1. Constraints

Added and tested the following constraints:

| Table | Constraint | Rule |
|---|---|---|
| products | `chk_products_price` | Price must be greater than 0 |
| order_items | `chk_order_items_quantity` | Quantity must be greater than 0 |
| order_items | `chk_order_items_unit_price` | Unit price must be greater than 0 |

Also verified existing constraints:
- PRIMARY KEY
- UNIQUE email
- NOT NULL customer name
- FOREIGN KEY relationships
- DEFAULT city value (`Not provided`)

Invalid inserts were tested and rejected by MySQL.

## 2. Composite Indexes

Created two composite indexes:

- `idx_orders_customer_date` on `orders(customer_id, order_date)`
- `idx_order_items_product_quantity` on `order_items(product_id, quantity)`

Used `EXPLAIN` to compare the orders query with and without the first composite index.

The indexed query used `idx_orders_customer_date`.

## 3. Reporting View

Created the view `vw_category_sales`.

It reports:
- Category name
- Total units sold
- Number of orders
- Total revenue

Verified the view using `SHOW FULL TABLES` and `SELECT`.

## 4. Cascading Deletes

Created separate test tables:
- `cascade_test_parent`
- `cascade_test_child`

Added a foreign key with `ON DELETE CASCADE`.

After deleting the parent record, verified that both parent and child tables contained zero records.

The existing ecommerce tables and data were not used for this destructive test.

## 5. Evidence Files

| File | Purpose |
|---|---|
| `constraints.sql` | Constraint definitions |
| `indexes.sql` | Composite index and EXPLAIN query |
| `views.sql` | Reporting view |
| `cascade.sql` | Cascading delete demonstration |
| `output.txt` | SQL execution evidence |

## 6. Key Learnings

- Constraints enforce data integrity.
- Composite indexes can improve queries filtering on multiple columns.
- `EXPLAIN` helps understand query execution plans.
- Views simplify reporting queries.
- `ON DELETE CASCADE` automatically removes related child records.

## 7. Execution Environment

- Database: MySQL 8.0
- Database name: `ecommerce_db`
