
USE ecommerce_db;

-- Remove old test tables if they exist
DROP TABLE IF EXISTS cascade_test_child;
DROP TABLE IF EXISTS cascade_test_parent;

-- Create parent table
CREATE TABLE cascade_test_parent (
    parent_id INT PRIMARY KEY,
    parent_name VARCHAR(100) NOT NULL
);

-- Create child table with ON DELETE CASCADE
CREATE TABLE cascade_test_child (
    child_id INT PRIMARY KEY,
    parent_id INT NOT NULL,
    child_name VARCHAR(100) NOT NULL,
    CONSTRAINT fk_cascade_parent
        FOREIGN KEY (parent_id)
        REFERENCES cascade_test_parent(parent_id)
        ON DELETE CASCADE
);

-- Insert one parent record
INSERT INTO cascade_test_parent
VALUES (1, 'Parent A');

-- Insert two child records
INSERT INTO cascade_test_child
VALUES
(101, 1, 'Child A'),
(102, 1, 'Child B');

-- Check records before deleting parent
SELECT * FROM cascade_test_parent;
SELECT * FROM cascade_test_child;

-- Delete the parent record
DELETE FROM cascade_test_parent
WHERE parent_id = 1;

-- Check records after deleting parent
SELECT * FROM cascade_test_parent;
SELECT * FROM cascade_test_child;
