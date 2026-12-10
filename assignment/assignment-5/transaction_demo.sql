
-- ASSIGNMENT 5: TRANSACTION DEMONSTRATION

-- Reset test table for repeatable demonstration
DROP TABLE IF EXISTS bank_account;

-- Create bank account table
CREATE TABLE bank_account (
    account_id INT PRIMARY KEY,
    account_holder VARCHAR(50) NOT NULL,
    balance NUMERIC(10,2) NOT NULL CHECK (balance >= 0)
);

-- Insert initial account balances
INSERT INTO bank_account
VALUES
(1, 'Arun', 5000.00),
(2, 'Priya', 3000.00);

-- Display initial balances
SELECT * FROM bank_account ORDER BY account_id;

-- TRANSACTION 1: COMMIT
BEGIN;

UPDATE bank_account
SET balance = balance - 1000
WHERE account_id = 1;

UPDATE bank_account
SET balance = balance + 1000
WHERE account_id = 2;

COMMIT;

-- Display committed balances
SELECT * FROM bank_account ORDER BY account_id;

-- TRANSACTION 2: ROLLBACK
BEGIN;

UPDATE bank_account
SET balance = balance - 500
WHERE account_id = 1;

UPDATE bank_account
SET balance = balance + 500
WHERE account_id = 2;

ROLLBACK;

-- Display final balances after rollback
SELECT * FROM bank_account ORDER BY account_id;
