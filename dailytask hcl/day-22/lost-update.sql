USE banking_lab_db;

-- SESSION 1
START TRANSACTION;

SELECT balance
FROM accounts
WHERE account_id = 1;

-- SESSION 2
START TRANSACTION;

SELECT balance
FROM accounts
WHERE account_id = 1;

-- SESSION 1
UPDATE accounts
SET balance = 900
WHERE account_id = 1;

COMMIT;

-- SESSION 2
UPDATE accounts
SET balance = 1200
WHERE account_id = 1;

COMMIT;

-- Verify the lost update
SELECT balance
FROM accounts
WHERE account_id = 1;