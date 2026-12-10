
USE ecommerce_db;

-- Reporting view: sales summary by product category
CREATE OR REPLACE VIEW vw_category_sales AS
SELECT
    c.category_id,
    c.category_name,
    SUM(oi.quantity) AS total_units_sold,
    COUNT(DISTINCT o.order_id) AS total_orders,
    SUM(oi.quantity * oi.unit_price) AS total_revenue
FROM categories c
JOIN products p
    ON c.category_id = p.category_id
JOIN order_items oi
    ON p.product_id = oi.product_id
JOIN orders o
    ON oi.order_id = o.order_id
GROUP BY
    c.category_id,
    c.category_name;
    
-- Display the category sales report
SELECT *
FROM vw_category_sales
ORDER BY total_revenue DESC;
