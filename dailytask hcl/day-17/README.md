# Day 17 – Java 9–21 Features + Immutable Collections & Modern APIs

## Objective
Explore modern Java features introduced between Java 9 and Java 21, including records, sealed interfaces, pattern matching, text blocks, immutable collections, and modern String APIs.

## Technologies Used
- Java 17 (Preview features enabled)
- Records
- Sealed Interfaces
- Switch Expressions
- Pattern Matching for switch (Preview in Java 17)
- Text Blocks
- var keyword
- Immutable Collections
- Modern String Methods

## 1. Records
Records provide a concise way to create immutable data carrier classes.

Implemented:
- Circle
- Rectangle
- Triangle

Compact constructors validate input values and prevent invalid dimensions.

## 2. Sealed Interfaces
The Shape interface is declared as a sealed interface.

It permits only:
- Circle
- Rectangle
- Triangle

This restricts which classes can implement Shape.

## 3. Switch Expressions and Pattern Matching
A switch expression calculates the area based on the shape type.

Each permitted shape has a corresponding case, making the switch exhaustive.

## 4. Text Blocks
A multiline invoice email template is created using Java text blocks.

This improves readability compared with traditional string concatenation.

## 5. Immutable Collections
Demonstrated:
- List.of()
- Set.of()
- Map.of()

These methods create unmodifiable collections.

Attempting to modify the List results in an UnsupportedOperationException.

## 6. Modern String Methods
Demonstrated:
- isBlank() – checks whether a string is empty or contains only whitespace.
- strip() – removes leading and trailing whitespace.
- lines() – processes a multiline string as a stream of lines.
- repeat() – repeats a string a specified number of times.

## 7. var Keyword
The var keyword enables local variable type inference.

The compiler determines the variable type from its assigned value.

## 8. Record Validation
Compact constructors validate record values.

An invalid circle radius throws an IllegalArgumentException.

## Execution Results

| Shape | Area |
|---|---:|
| Circle | 78.54 |
| Rectangle | 40.00 |
| Triangle | 24.00 |

Other verified results:
- Invoice email generated successfully.
- Immutable collection modification rejected.
- String methods executed successfully.
- Record validation rejected an invalid radius.
- Program completed successfully.

## Compilation and Execution

Compile:

```powershell
javac --enable-preview --release 17 ModernJavaLab.java
```

Run:

```powershell
java --enable-preview ModernJavaLab
```

## Conclusion
Successfully implemented and tested modern Java features using Java 17 preview support for pattern matching in switch expressions.

The exercise demonstrates cleaner data modeling with records, controlled inheritance with sealed interfaces, immutable collections, and modern APIs.
