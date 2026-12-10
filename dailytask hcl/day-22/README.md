# Day 22 – Database Transactions

## Objective
Understand database transactions and concurrency control using MySQL and InnoDB.

## Topics Practised

### 1. COMMIT
Transferred 200 from Arun's account to Priya's account.

- Arun: 1000 → 800
- Priya: 500 → 700

The changes were permanently saved using `COMMIT`.

### 2. ROLLBACK
Forced a transaction failure by attempting to set Priya's balance to a negative value.

The CHECK constraint rejected the update. `ROLLBACK` cancelled the transaction, preserving the original balances.

### 3. Lost Update Problem
Used two MySQL sessions to demonstrate how concurrent transactions can overwrite each other's changes.

The final balance became 1200 instead of the expected 900 because Session 2 overwrote Session 1's update with a stale value.

### 4. SELECT ... FOR UPDATE
Used row-level locking to prevent the lost update.

- Session 1 locked Arun's account.
- Session 2 waited for the lock.
- Session 1 deducted 100 and committed.
- Session 2 read the updated balance of 900, added 200, and committed.

Final balance: 1100.

## Files

| File | Description |
|---|---|
| setup.sql | Database and table setup |
| commit-transfer.sql | Successful transfer using COMMIT |
| rollback-transfer.sql | Failed transfer using ROLLBACK |
| lost-update.sql | Two-session lost update demonstration |
| pessimistic-locking.sql | Row-level locking with FOR UPDATE |
| output.txt | MySQL execution evidence |

## Technologies
- MySQL 8.0
- InnoDB storage engine
- SQL transactions
- Row-level locking

## Result
Successfully practised transaction management, rollback, concurrency problems, and pessimistic locking using `SELECT ... FOR UPDATE`.