USE banking_lab_db;

START TRANSACTION;

-- Transfer 200 from Arun to Priya
UPDATE accounts
SET balance = balance - 200
WHERE account_id = 1;

UPDATE accounts
SET balance = balance + 200
WHERE account_id = 2;

COMMIT;

-- Verify balances
SELECT * FROM accounts;