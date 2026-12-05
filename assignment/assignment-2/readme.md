@'
# Assignment 2 – Java Streams, Optional and Functional Interfaces

## 1. Introduction

This assignment demonstrates Java Stream API, Optional, Text Blocks, Switch Expressions and Functional Interfaces through a Student Performance Report application.

The application stores student details and calculates academic statistics while safely handling student searches.

## 2. Functional Interfaces

Functional interfaces contain a single abstract method and can be implemented using lambda expressions.

- **Predicate:** Used to test a condition and return a boolean value. In this application, it checks whether a student's marks are greater than or equal to 50.
- **Function:** Used to transform one object into another. Here, it converts student information into a display string and maps student marks to grades.
- **Consumer:** Accepts a value and performs an operation without returning a result. Here, `System.out::println` prints student information and report details.

## 3. Stream Operations

The Stream API processes collections of data efficiently.

- **stream():** Creates a stream from the student collection.
- **filter():** Selects students who scored 50 or above.
- **count():** Calculates the number of passed students.
- **mapToDouble():** Converts student marks into a stream of double values.
- **summaryStatistics():** Calculates the count, maximum, minimum, sum and average of marks.
- **max():** Finds the student with the highest marks.
- **map():** Converts student objects into display strings.
- **forEach():** Performs an action for every resulting element.

## 4. Optional

Optional is a Java class used to represent a value that may or may not be present.

In this application, `findFirst()` searches for a student using their ID. The result is stored in an Optional object. `ifPresentOrElse()` displays the student details if found or an appropriate message if no student exists.

This helps avoid directly accessing a potentially missing result.

## 5. Text Blocks and Switch Expressions

**Text Blocks:** Introduced in Java 15, text blocks use triple quotation marks (`"""`) to create readable multi-line strings. They are used to generate the student performance report.

**Switch Expressions:** Used to assign grades based on marks. They return a value directly and use arrow labels to map mark ranges to grades A, B, C, D, E and F.

## 6. Conclusion

This assignment demonstrates how Java functional programming features simplify collection processing, filtering, calculations, data transformation and safe searching. The Stream API and functional interfaces make the code more readable and maintainable.
'@ | Set-Content -Encoding UTF8 "assignment/assignment-2/README.md"