# Design rationale and class sketches

## 1. Single Responsibility Principle (SRP)

### Before refactoring

Imagine one `UserManager` class that:
- checks whether a user's name and email are valid;
- saves user data to a database;
- sends a welcome email.

This class has three reasons to change: validation rules may change, storage may change,
or the email provider may change. That is an SRP violation because the class has multiple
responsibilities.

### After refactoring

```text
                 +----------------------+
                 | UserRegistration     |
                 | Service              |
                 +----------------------+
                   |        |         |
                   v        v         v
             +---------+ +-----------+ +------------+
             | User    | | User      | | Email      |
             |Validator| |Repository | |Sender      |
             +---------+ +-----------+ +------------+
                              ^
                              |
                    InMemoryUserRepository
```

- `UserValidator` owns validation rules.
- `UserRepository` owns the persistence contract; `InMemoryUserRepository` is a
  simple demonstration implementation.
- `EmailSender` owns the email-sending contract.
- `UserRegistrationService` coordinates registration by depending on these abstractions.

Each class now has one focused reason to change.

## 2. Strategy pattern

```text
             +----------------------+
             |   DiscountStrategy   |
             | + apply(amount)      |
             +----------------------+
                    ^         ^
                    |         |
       +----------------+  +----------------+
       | Percentage     |  | FixedDiscount  |
       | DiscountStrategy| | Strategy       |
       +----------------+  +----------------+
                    \         /
                     \       /
                  +----------------+
                  | CheckoutService|
                  +----------------+
```

`CheckoutService` accepts a `DiscountStrategy` in its constructor. The caller can
select a percentage discount or a fixed-amount discount without changing checkout logic.

## 3. Constructor injection

`UserRegistrationService` receives `UserRepository` and `EmailSender` in its constructor.
`CheckoutService` receives `DiscountStrategy` in its constructor. Both depend on
interfaces rather than concrete implementations. This makes implementations replaceable
and simplifies testing.

## 4. Appropriate use cases for other patterns

- **Factory:** create a notification sender based on a configured channel (email, SMS,
  or push). Centralizes object creation when the choice varies at runtime.
- **Adapter:** wrap a third-party payment provider whose method names or data format do
  not match the application's `PaymentGateway` interface.
- **Repository:** provide a `ProductRepository` abstraction so business services do not
  contain SQL or persistence-specific code.
- **Builder:** construct a complex `Report` with optional title, date range, filters,
  and output format without a long constructor with many parameters.

## 5. Why not add patterns everywhere?

A pattern is useful when it solves a real problem such as changing algorithms,
isolating external APIs, or simplifying complex object construction. Adding interfaces,
factories, and extra classes without such a need increases indirection and the number of
files developers must understand. It can make a small, stable feature harder to follow,
test, and maintain. Choose the simplest design that meets the current requirements.
