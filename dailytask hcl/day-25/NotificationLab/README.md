# Day 25 – Spring Core Concepts

## Project: NotificationLab

### 1. Objective

To understand the fundamentals of Spring Core and Spring Boot by building a simple notification application using dependency injection, Spring beans, bean scopes, and lifecycle callbacks.

### 2. Technologies Used

- Java 17
- Spring Boot 3.5.6
- Spring Core
- Maven
- VS Code

### 3. Concepts Implemented

#### Inversion of Control (IoC)

IoC means Spring manages object creation and dependency management instead of the programmer creating every required object manually.

#### Dependency Injection (DI)

Dependency Injection means providing the required dependencies to a class from outside.

This project uses constructor injection.

#### Spring Beans

A bean is an object managed by the Spring IoC container.

Annotations used:

- `@Component` – identifies a general Spring-managed component.
- `@Service` – identifies a service-layer class.
- `@Repository` – identifies a data-access-layer class.
- `@Configuration` – identifies a configuration class.
- `@Bean` – declares a bean through a configuration method.

#### NotificationSender Interface

The project contains two implementations:

- `EmailNotificationSender`
- `SmsNotificationSender`

Both implement the `NotificationSender` interface.

#### @Primary and @Qualifier

- `@Primary` marks the default implementation when multiple beans of the same type exist.
- `@Qualifier` explicitly selects a particular bean.

The project uses `@Primary` on the email sender and `@Qualifier("smsNotificationSender")` to select SMS in `NotificationService`.

#### Bean Scopes

**Singleton:**
- One instance per Spring ApplicationContext.
- Repeated requests return the same object.

**Prototype:**
- A new instance is created for each bean request.
- Demonstrated using `PrototypeDemo`.

#### Bean Lifecycle

The lifecycle is demonstrated using `LifecycleDemo`.

1. Constructor creates the object.
2. `@PostConstruct` executes after initialization and dependency injection.
3. The bean performs its business task.
4. `@PreDestroy` executes during Spring context shutdown.

#### ApplicationContext

`ApplicationContext` is the Spring IoC container used to retrieve and manage beans.

#### CommandLineRunner

`CommandLineRunner` executes application logic after the Spring application context has started.

### 4. Project Structure

```text
NotificationLab
├── pom.xml
├── README.md
└── src
    └── main
        └── java
            └── com
                └── hcl
                    └── notification
                        ├── NotificationApplication.java
                        ├── config
                        │   ├── NotificationConfig.java
                        │   └── NotificationMessage.java
                        ├── sender
                        │   ├── NotificationSender.java
                        │   ├── EmailNotificationSender.java
                        │   └── SmsNotificationSender.java
                        └── service
                            ├── NotificationService.java
                            ├── NotificationRepository.java
                            ├── SingletonDemo.java
                            ├── PrototypeDemo.java
                            └── LifecycleDemo.java
```

### 5. How to Run

Open the project folder in PowerShell and execute:

```powershell
mvn spring-boot:run
```

### 6. Expected Results

- SMS notification is selected using `@Qualifier`.
- Notification message is passed to the repository simulation.
- Configuration bean returns the configured welcome message.
- Singleton demonstration returns the same object.
- Prototype demonstration creates different objects.
- Bean lifecycle callbacks execute successfully.

### 7. CMS Project Application

The same concepts can be applied to the Blog and Content Publishing Platform:

| Spring concept | CMS application |
|---|---|
| `@Service` | AuthService, ContentService, EngagementService |
| `@Repository` | UserRepository, PostRepository, CommentRepository |
| `@Component` | Helper and strategy classes |
| Constructor injection | Inject repositories into services |
| `@Qualifier` | Select a specific notification or publishing strategy |
| Singleton | Default service and repository beans |

### 8. Conclusion

This practical exercise demonstrates how Spring manages objects and their dependencies through IoC and DI. It also demonstrates bean configuration, annotations, scopes, lifecycle callbacks, and the use of `@Primary` and `@Qualifier`.