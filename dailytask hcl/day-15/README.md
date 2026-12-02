# Day 15 – Optional & Date/Time API

## Objective
Learn Java Optional patterns and the modern Java Date/Time API by developing a Subscription Calculator.

## Concepts Covered

### 1. Optional API
- `Optional.of()` – Creates an Optional containing a non-null value.
- `Optional.ofNullable()` – Handles values that may be null.
- `Optional.empty()` – Creates an empty Optional.
- `map()` – Transforms a value inside Optional.
- `flatMap()` – Transforms a value into another Optional without nesting.
- `orElse()` – Provides a default value.
- `orElseGet()` – Generates a default value when Optional is empty.
- `orElseThrow()` – Throws an exception when a value is missing.

Optional should generally be used as a return type rather than as a field or method parameter.

### 2. Java Date/Time API
- `LocalDate` – Represents a date.
- `LocalDateTime` – Represents date and time without a time zone.
- `ZonedDateTime` – Represents date and time with a time zone.
- `Duration` – Calculates time-based differences.
- `Period` – Calculates date-based differences.
- `DateTimeFormatter` – Formats dates and times.
- `ZoneId` – Identifies time zones.

### 3. Practical Implementation: Subscription Calculator
The program implements:
- Subscription creation and customer details.
- Expiry date calculation using `plusMonths()`.
- Days remaining calculation using `ChronoUnit`.
- Grace period calculation using `plusDays()`.
- IST and UTC conversion using `ZonedDateTime`.
- Date and time formatting.
- Subscription lookup using `Optional`.
- Missing subscription handling with a custom `SubscriptionNotFoundException`.

## Sample Output

```text
===== SUBSCRIPTION DETAILS =====
Customer: Arun
Start Date: 01 December 2026
Expiry Date: 01 March 2027
Days Remaining: 89
Subscription Period: 3 months
Grace Period: 7 days
Grace Period End Date: 08 March 2027

===== OPTIONAL EXAMPLES =====
Optional.of(): true
Optional.ofNullable(): NO-COUPON
Optional.empty(): false
orElse(): DEFAULT-COUPON
orElseGet(): GENERATED-COUPON
map(): Arun
flatMap(): arun@example.com

===== SUBSCRIPTION SEARCH =====
Subscription Found: true
Found Customer: Arun
Missing Subscription Found: false
Exception Handled: Subscription ID 999 not found!
```

## Quality Requirements
- No method returns null.
- No use of `java.util.Date`.
- Find-by-ID lookup returns `Optional`.
- Missing subscriptions are handled using a custom exception.
- Modern `java.time` API is used for all date and time operations.

## How to Compile and Run

```powershell
javac SubscriptionCalculator.java
java SubscriptionCalculator
```

## Conclusion
This task demonstrates how Optional helps avoid null-related errors and how Java's modern Date/Time API simplifies subscription expiry, date calculations, formatting, and time-zone conversion.