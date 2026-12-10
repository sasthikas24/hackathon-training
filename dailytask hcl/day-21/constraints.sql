
USE ecommerce_db;

-- 1. Product price must be positive
ALTER TABLE products
ADD CONSTRAINT chk_products_price
CHECK (price > 0);

-- 2. Order quantity must be positive
ALTER TABLE order_items
ADD CONSTRAINT chk_order_items_quantity
CHECK (quantity > 0);

-- 3. Order item unit price must be positive
ALTER TABLE order_items
ADD CONSTRAINT chk_order_items_unit_price
CHECK (unit_price > 0);

-- 4. Default city when it is not provided
ALTER TABLE customers
ALTER COLUMN city SET DEFAULT 'Not provided';