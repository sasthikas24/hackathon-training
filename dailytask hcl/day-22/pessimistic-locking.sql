USE banking_lab_db;

-- SESSION 1
START TRANSACTION;

SELECT balance
FROM accounts
WHERE account_id = 1
FOR UPDATE;

-- SESSION 2
START TRANSACTION;

SELECT balance
FROM accounts
WHERE account_id = 1
FOR UPDATE;

-- SESSION 1
UPDATE accounts
SET balance = balance - 100
WHERE account_id = 1;

COMMIT;

-- SESSION 2 continues after Session 1 releases the lock
UPDATE accounts
SET balance = balance + 200
WHERE account_id = 1;

COMMIT;

-- Verify final balance
SELECT balance
FROM accounts
WHERE account_id = 1;