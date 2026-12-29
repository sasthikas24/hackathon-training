# Day 35 — Code Review Notes

## Review checklist

| Review area | Review result |
|---|---|
| Controller responsibilities | HTTP mapping and request validation only |
| Service responsibilities | Business rules and transaction boundaries |
| Repository responsibilities | Database access through Spring Data JPA |
| Entity design | Persistent fields and database constraints defined |
| DTO validation | Required fields, lengths, email and salary validated |
| Error handling | 400, 404 and 409 responses handled centrally |
| Transactions | Read-only default; write methods transactional |
| API documentation | Swagger UI and OpenAPI endpoints configured |
| Dependency injection | Constructor injection used |
| Secrets and configuration | No credentials or secrets committed |

## Review comments and resolutions

1. **Comment:** Avoid placing business rules in the controller.
   **Resolution:** Duplicate-email checks and employee lookup rules are implemented in `EmployeeService`.

2. **Comment:** Validate request data at the API boundary.
   **Resolution:** `EmployeeRequest` contains Jakarta validation constraints and controller methods use `@Valid`.

3. **Comment:** Define transaction boundaries for database changes.
   **Resolution:** Create, update and delete operations use `@Transactional`; class-level reads are read-only.

4. **Comment:** Return useful HTTP status codes for common failures.
   **Resolution:** Central exception handling maps validation, not-found and duplicate-data cases to 400, 404 and 409.

5. **Comment:** Keep persistence details out of the controller.
   **Resolution:** Controller calls the service, and the service uses the repository.

## Reviewer sign-off
Reviewer: [Partner name]
Review date: [DD-MM-YYYY]
Status: [Pending partner review / Approved]

Replace the placeholders with the actual partner review details. Do not mark the PR as approved until the review has happened.
