USE ecommerce_db;

-- EXPLAIN before creating the composite index
EXPLAIN
SELECT order_id, customer_id, order_date
FROM orders
WHERE customer_id = 1
AND order_date BETWEEN '2026-01-01' AND '2026-12-31';