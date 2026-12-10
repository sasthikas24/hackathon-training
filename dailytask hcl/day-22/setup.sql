
CREATE DATABASE IF NOT EXISTS banking_lab_db;

USE banking_lab_db;

CREATE TABLE IF NOT EXISTS accounts (
    account_id INT PRIMARY KEY,
    account_holder VARCHAR(100) NOT NULL,
    balance DECIMAL(12,2) NOT NULL,
    CONSTRAINT chk_account_balance
        CHECK (balance >= 0)
) ENGINE = InnoDB;

INSERT INTO accounts (account_id, account_holder, balance)
VALUES
(1, 'Arun', 1000.00),
(2, 'Priya', 500.00);
