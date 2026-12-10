# Assessment 1 - Question 1
## Student Performance Analytics and Management System

### Objective
A Java application that manages student academic records and analyzes student performance.

### Features
- Stores student details and marks in three subjects.
- Uses 10 student records.
- Filters students scoring above 75%.
- Calculates average percentage.
- Identifies the highest-scoring student.
- Groups students by department.
- Sorts students by total marks.
- Displays the top three students.
- Uses Optional to handle unavailable student records.
- Generates a department-wise performance report asynchronously using CompletableFuture.

### Java Concepts Used
- Classes and objects
- Encapsulation and immutability
- Lambda expressions and method references
- Predicate and Streams API
- Collectors.groupingBy()
- Comparator
- Optional
- CompletableFuture
- Immutable collections using List.of()

### How to Compile and Run

```powershell
javac -d out src\Student.java src\StudentPerformanceAnalytics.java
java -cp out StudentPerformanceAnalytics