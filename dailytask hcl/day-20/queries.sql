
USE ecommerce_db;

-- Q1. Find customers who have never placed orders.
-- Concept: LEFT JOIN + IS NULL
SELECT c.customer_id, c.customer_name, c.email
FROM customers c
LEFT JOIN orders o
ON c.customer_id = o.customer_id
WHERE o.order_id IS NULL;


-- Q2. Calculate total revenue per category.
-- Concept: JOIN + GROUP BY
SELECT c.category_name,
       SUM(oi.quantity * oi.unit_price) AS total_revenue
FROM categories c
JOIN products p ON c.category_id = p.category_id
JOIN order_items oi ON p.product_id = oi.product_id
GROUP BY c.category_id, c.category_name
ORDER BY total_revenue DESC;


-- Q3. Find categories with average order value above 10000.
-- Concept: GROUP BY + HAVING
SELECT c.category_name,
       AVG(oi.quantity * oi.unit_price) AS average_order_value
FROM categories c
JOIN products p ON c.category_id = p.category_id
JOIN order_items oi ON p.product_id = oi.product_id
GROUP BY c.category_id, c.category_name
HAVING AVG(oi.quantity * oi.unit_price) > 10000;


-- Q4. Display employee and manager names.
-- Concept: SELF JOIN
SELECT e.employee_name AS employee,
       m.employee_name AS manager
FROM employees e
LEFT JOIN employees m
ON e.manager_id = m.employee_id;


-- Q5. Display a combined list of products and suppliers.
-- Concept: UNION
SELECT product_name AS name, 'Product' AS type
FROM products

UNION

SELECT supplier_name AS name, 'Supplier' AS type
FROM suppliers;


-- Q6. Find total orders placed by each customer.
-- Concept: LEFT JOIN + COUNT
SELECT c.customer_name,
       COUNT(o.order_id) AS total_orders
FROM customers c
LEFT JOIN orders o
ON c.customer_id = o.customer_id
GROUP BY c.customer_id, c.customer_name
ORDER BY total_orders DESC;


-- Q7. Find the top 5 best-selling products.
-- Concept: GROUP BY + ORDER BY + LIMIT
SELECT p.product_name,
       SUM(oi.quantity) AS total_quantity_sold
FROM products p
JOIN order_items oi
ON p.product_id = oi.product_id
GROUP BY p.product_id, p.product_name
ORDER BY total_quantity_sold DESC
LIMIT 5;


-- Q8. Find customers who spent more than 50000.
-- Concept: JOIN + GROUP BY + HAVING
SELECT c.customer_name,
       SUM(oi.quantity * oi.unit_price) AS total_spent
FROM customers c
JOIN orders o ON c.customer_id = o.customer_id
JOIN order_items oi ON o.order_id = oi.order_id
GROUP BY c.customer_id, c.customer_name
HAVING SUM(oi.quantity * oi.unit_price) > 50000
ORDER BY total_spent DESC;


-- Q9. Find monthly sales revenue.
-- Concept: GROUP BY + SUM
SELECT DATE_FORMAT(o.order_date, '%Y-%m') AS sales_month,
       SUM(oi.quantity * oi.unit_price) AS monthly_revenue
FROM orders o
JOIN order_items oi ON o.order_id = oi.order_id
GROUP BY DATE_FORMAT(o.order_date, '%Y-%m')
ORDER BY sales_month;


-- Q10. Find products that have never been ordered.
-- Concept: LEFT JOIN + IS NULL
SELECT p.product_id, p.product_name
FROM products p
LEFT JOIN order_items oi
ON p.product_id = oi.product_id
WHERE oi.item_id IS NULL;
