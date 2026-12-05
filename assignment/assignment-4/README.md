
# Assignment 4: Maven Build and Debugging

## Student Details
- Name: [Enter your name]
- Assignment: 4

## Problem Statement
Create a Maven Java project, add an external dependency, execute Maven build
phases, debug a logical defect, and analyze a Java stack trace.

## Approach
- Created a Maven project using the standard directory structure.
- Added JUnit Jupiter 5.11.4 as an external dependency.
- Used Maven compile, test, and package phases.
- Tested a student marks average calculator.
- Analyzed and corrected an integer division defect.
- Created a NullPointerException to study stack trace analysis.

## External Dependency
JUnit Jupiter 5.11.4

Purpose: JUnit is used to write and execute automated unit tests
to verify the correctness of Java methods.

## Logical Defect and Debugging
The original calculation was:

    return total / marks.length;

Problem: Both operands were integers, so Java performed integer division
and discarded the decimal portion.

Example:
Expected average: 84.2
Incorrect result: 84.0

Correction:

    return (double) total / marks.length;

The total is converted to double before division, preserving decimal values.

Debugging approach:
- Set a breakpoint inside the calculateAverage method.
- Inspected total and marks.length.
- Stepped through the calculation.
- Identified integer division as the cause.
- Corrected the calculation using a double conversion.

## Stack Trace Analysis
Exception: java.lang.NullPointerException

Likely source:
The program calls length() on studentName while it is null.

Next debugging step:
Inspect the line number in the stack trace, set a breakpoint before
the method call, inspect studentName, and initialize or validate it.

## Build and Test
Commands executed:
- mvn compile
- mvn test
- mvn package

JUnit tests verify:
- Average calculation
- Empty marks validation
- Null marks validation

## Learning Reflection
Learned Maven project structure, dependency management, build lifecycle,
JUnit testing, debugging with breakpoints, variable inspection,
and stack trace analysis.
