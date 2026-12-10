USE banking_lab_db;

START TRANSACTION;

-- Deduct 100 from Arun
UPDATE accounts
SET balance = balance - 100
WHERE account_id = 1;

-- Force a failure using the CHECK constraint
UPDATE accounts
SET balance = -1
WHERE account_id = 2;

-- Cancel the transaction
ROLLBACK;

-- Verify that balances remain unchanged
SELECT * FROM accounts;