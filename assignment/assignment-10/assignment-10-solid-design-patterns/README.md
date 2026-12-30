# Assignment 10 — SOLID and Design Patterns

A small Java 17 Maven project demonstrating the Single Responsibility Principle (SRP),
Strategy pattern, and constructor injection. It also documents suitable use cases for
Factory, Adapter, Repository, and Builder patterns.

## Requirements
- Java 17+
- Maven 3.8+

## Project structure

```text
assignment-10-solid-design-patterns/
├── pom.xml
├── README.md
├── DESIGN.md
└── src/
    └── main/
        └── java/
            └── com/
                └── hackathon/
                    └── assignment10/
                        ├── Main.java
                        ├── registration/
                        │   ├── EmailSender.java
                        │   ├── InMemoryUserRepository.java
                        │   ├── User.java
                        │   ├── UserRepository.java
                        │   ├── UserRegistrationService.java
                        │   └── UserValidator.java
                        └── pricing/
                            ├── CheckoutService.java
                            ├── DiscountStrategy.java
                            ├── FixedDiscountStrategy.java
                            └── PercentageDiscountStrategy.java
```

## What is demonstrated?

1. **SRP refactoring:** validation, persistence, and email sending are separated into
   `UserValidator`, `UserRepository`, and `EmailSender`. `UserRegistrationService`
   coordinates the workflow instead of implementing all three responsibilities.
2. **Strategy:** `DiscountStrategy` defines a common contract. Percentage and fixed
   discount implementations can be substituted without changing `CheckoutService`.
3. **Constructor injection:** `UserRegistrationService` and `CheckoutService` receive
   abstractions through their constructors.
4. **Other patterns:** see `DESIGN.md` for Factory, Adapter, Repository, and Builder
   use cases, with simple sketches.
5. **Pattern trade-offs:** the design rationale explains why unnecessary patterns add
   complexity.

## Run the example

From this project directory:

```bash
mvn clean package
mvn exec:java
```

If the Exec Maven Plugin is not available in your environment, run the compiled
`com.hackathon.assignment10.Main` class from your IDE after building with `mvn package`.

## Expected sample output

```text
Registration successful for: learner@example.com
Percentage discount total: 900.0
Fixed discount total: 850.0
```
