
USE ecommerce_db;

-- 1. Categories
INSERT INTO categories (category_name) VALUES
('Electronics'),
('Clothing'),
('Books'),
('Home Appliances'),
('Sports');

-- 2. Suppliers
INSERT INTO suppliers (supplier_name, city) VALUES
('Tech World', 'Chennai'),
('Fashion Hub', 'Bangalore'),
('Book House', 'Mumbai'),
('Home Needs', 'Hyderabad'),
('Sports Point', 'Pune');

-- 3. Products
INSERT INTO products (product_name, price, category_id, supplier_id) VALUES
('Laptop', 55000, 1, 1),
('Smartphone', 25000, 1, 1),
('Headphones', 3000, 1, 1),
('T-Shirt', 800, 2, 2),
('Jeans', 1800, 2, 2),
('Novel', 500, 3, 3),
('SQL Guide', 900, 3, 3),
('Washing Machine', 22000, 4, 4),
('Refrigerator', 30000, 4, 4),
('Cricket Bat', 2500, 5, 5),
('Football', 1200, 5, 5),
('Unused Camera', 40000, 1, 1);

-- 4. Customers
INSERT INTO customers (customer_name, email, city) VALUES
('Arun Kumar', 'arun@example.com', 'Chennai'),
('Priya Sharma', 'priya@example.com', 'Bangalore'),
('Rahul Verma', 'rahul@example.com', 'Mumbai'),
('Sneha Reddy', 'sneha@example.com', 'Hyderabad'),
('Karthik Raj', 'karthik@example.com', 'Chennai'),
('Divya Mohan', 'divya@example.com', 'Pune'),
('Anitha Ravi', 'anitha@example.com', 'Mumbai'),
('Vijay Kumar', 'vijay@example.com', 'Bangalore'),
('Meena Suresh', 'meena@example.com', 'Chennai'),
('Ajay Patel', 'ajay@example.com', 'Hyderabad');

-- 5. Orders
INSERT INTO orders (customer_id, order_date) VALUES
(1, '2026-01-10'),
(2, '2026-01-15'),
(3, '2026-02-05'),
(1, '2026-02-12'),
(4, '2026-02-20'),
(5, '2026-03-01'),
(6, '2026-03-05'),
(2, '2026-03-10'),
(7, '2026-03-15'),
(8, '2026-04-01'),
(3, '2026-04-05'),
(9, '2026-04-10');

-- 6. Order items
INSERT INTO order_items (order_id, product_id, quantity, unit_price) VALUES
(1, 1, 1, 55000),
(1, 3, 2, 3000),
(2, 4, 3, 800),
(2, 5, 1, 1800),
(3, 2, 1, 25000),
(3, 6, 2, 500),
(4, 7, 2, 900),
(4, 3, 1, 3000),
(5, 8, 1, 22000),
(5, 9, 1, 30000),
(6, 10, 2, 2500),
(6, 11, 3, 1200),
(7, 6, 4, 500),
(7, 7, 2, 900),
(8, 1, 1, 55000),
(8, 2, 1, 25000),
(9, 4, 5, 800),
(9, 5, 2, 1800),
(10, 9, 1, 30000),
(10, 8, 1, 22000),
(11, 2, 2, 25000),
(11, 3, 3, 3000),
(12, 10, 1, 2500),
(12, 11, 2, 1200);

-- 7. Employees
INSERT INTO employees (employee_id, employee_name, manager_id) VALUES
(1, 'Ramesh', NULL),
(2, 'Suresh', 1),
(3, 'Kavya', 1),
(4, 'Anand', 2),
(5, 'Divya', 2),
(6, 'Rahul', 3),
(7, 'Priya', 3);

-- Verify records
SELECT COUNT(*) AS total_categories FROM categories;
SELECT COUNT(*) AS total_suppliers FROM suppliers;
SELECT COUNT(*) AS total_products FROM products;
SELECT COUNT(*) AS total_customers FROM customers;
SELECT COUNT(*) AS total_orders FROM orders;
SELECT COUNT(*) AS total_order_items FROM order_items;
SELECT COUNT(*) AS total_employees FROM employees;
