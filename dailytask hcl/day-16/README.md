
# Day 16 - Concurrency Essentials

## Project: Price Aggregator

### Objective
Fetch product prices from three simulated suppliers using different
Java concurrency approaches and compare execution times.

### Concepts Covered

1. Threads vs Executors
2. ExecutorService and thread pools
3. Callable and Runnable
4. Future and Future.get()
5. CompletableFuture
6. supplyAsync()
7. thenApply()
8. thenCombine()
9. allOf()
10. exceptionally()
11. Exception handling in asynchronous tasks
12. Parallel availability checking

### Implementation

#### 1. Sequential Execution
Fetches prices from three suppliers one after another.

#### 2. ExecutorService + Callable + Future
Uses a fixed thread pool to fetch prices concurrently.
Future.get() retrieves the results and blocks until they are available.

#### 3. CompletableFuture
Fetches supplier prices asynchronously.
Uses thenApply() for transformation, thenCombine() for combining
results, allOf() for waiting and exceptionally() for failure handling.

#### 4. Practical Application
Implements parallel warehouse availability checking using
CompletableFuture.

### Execution Time Comparison

| Approach | Execution Time |
|---|---:|
| Sequential | 4555 ms |
| ExecutorService | 2019 ms |
| CompletableFuture | 2023 ms |

### Failure Handling
Supplier C is deliberately made unavailable.
exceptionally() handles the failure and returns a fallback price of 0.0.

The program continues without crashing.

### Conclusion
Concurrent execution is significantly faster than sequential execution
for simulated slow supplier requests.

Asynchronous programming is useful for I/O-bound operations where
tasks can execute independently.

It may not improve CPU-bound operations automatically.

### Technologies
- Java 17
- ExecutorService
- Callable
- Future
- CompletableFuture
