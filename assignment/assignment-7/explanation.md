# Assignment 7 – Spring Security and JWT

## 1. Introduction

This assignment demonstrates authentication and authorization using Spring Security and JSON Web Tokens (JWT).

The application provides:
- Public login endpoint.
- JWT-based authentication.
- ADMIN and STUDENT roles.
- Role-based access control.
- Stateless session management.
- Password encryption using BCrypt.

## 2. JWT Authentication Flow

### Login-to-Protected-Request Flow

```text
                 CLIENT
                    |
                    |
              Login Request
          Username + Password
                    |
                    v
              AUTH CONTROLLER
                    |
                    v
          AUTHENTICATION MANAGER
                    |
                    v
             USER DETAILS SERVICE
                    |
                    v
           Validate Credentials
                    |
              +-----+-----+
              |           |
          Invalid       Valid
              |           |
              v           v
           401 Error   Generate JWT
                           |
                           v
                     Return JWT
                           |
                           v
                    CLIENT STORES
                       TOKEN
                           |
                           |
                 Protected Request
                   Bearer Token
                           |
                           v
                    JWT SERVICE
                           |
                           v
                Validate Signature
                   and Expiry
                           |
                           v
                 Load User Details
                           |
                           v
                Set Security Context
                           |
                           v
                 SPRING SECURITY
                           |
                           v
                 Check User Role
                           |
                  +--------+--------+
                  |                 |
               Allowed           Denied
                  |                 |
                  v                 v
              Controller       403 Forbidden
                  |
                  v
             API Response
```

### Explanation

1. The client sends a username and password to the login endpoint.
2. AuthenticationManager validates the credentials.
3. UserDetailsService retrieves the user information.
4. If credentials are valid, JwtService generates a signed JWT.
5. The server returns the token to the client.
6. The client sends the token in the Authorization header for protected requests.
7. JwtService validates the signature and expiration.
8. Spring Security establishes authentication in the SecurityContext.
9. Spring Security checks the user's role.
10. The request is either allowed or denied.

## 3. Application Endpoints

| Endpoint | Access |
|---|---|
| POST /api/auth/login | Public |
| GET /api/student/profile | STUDENT |
| GET /api/admin/dashboard | ADMIN |

### Test Credentials

Student:
- Username: student_test
- Password: StudentTest@123
- Role: STUDENT

Admin:
- Username: admin_test
- Password: AdminTest@123
- Role: ADMIN

These are demonstration credentials only.

## 4. JWT Token Expiration

The application configures token expiration using:

```properties
jwt.expiration=900000
```

900000 milliseconds equals 15 minutes.

After expiration, the token must no longer be accepted.

Short-lived tokens reduce the time available to misuse a stolen token.

## 5. JWT Signature Validation

JWT contains three parts:

1. Header
2. Payload
3. Signature

The signature protects the token's integrity.

The application verifies the token using:

```java
Jwts.parser()
    .verifyWith(secretKey)
    .build()
    .parseSignedClaims(token)
    .getPayload();
```

If the signature is invalid or the token has expired, parsing fails and authentication is not established.

JWT payloads are encoded, not encrypted. Sensitive information such as passwords must never be stored inside the token.

## 6. Refresh Token Risks

A refresh token allows a client to obtain a new access token without repeatedly entering credentials.

However, refresh tokens introduce security risks:

1. A stolen refresh token can allow an attacker to obtain new access tokens.
2. Long-lived refresh tokens increase the impact of token theft.
3. Reusing refresh tokens can make replay attacks possible.
4. Improper storage can expose refresh tokens.
5. Failure to revoke compromised refresh tokens can allow continued unauthorized access.

Security recommendations:

- Store refresh tokens securely.
- Use refresh-token rotation.
- Detect refresh-token reuse.
- Revoke tokens during logout or suspected compromise.
- Set appropriate expiration periods.

Refresh-token functionality is discussed as part of this assignment; it is not implemented in this application.

## 7. Security Configuration Review

The following are weaknesses or missing controls that should be addressed in a sample or production security configuration.

### 1. Plain-text password storage

Storing passwords directly is dangerous.

Improvement: Use BCryptPasswordEncoder or another strong password hashing algorithm.

### 2. Missing JWT signature validation

Accepting tokens without checking their signatures allows forged tokens.

Improvement: Verify the JWT signature using a secure signing key.

### 3. Missing token expiration validation

Tokens without expiry can remain valid indefinitely.

Improvement: Configure short-lived access tokens and validate expiration.

### 4. Missing role-based authorization

Authentication alone does not determine what a user can access.

Improvement: Apply role-based endpoint restrictions.

### 5. Stateful session management

Unnecessary server-side sessions complicate stateless JWT authentication.

Improvement: Configure SessionCreationPolicy.STATELESS.

### 6. Hardcoded JWT secrets

Hardcoded secrets can be exposed through source code repositories.

Improvement: Store signing keys in environment variables or a secure secrets manager.

### 7. Missing rate limiting

Unrestricted login attempts can enable brute-force attacks.

Improvement: Add rate limiting and account protection mechanisms.

### 8. Missing refresh-token revocation

A compromised refresh token could remain usable.

Improvement: Implement refresh-token rotation and revocation if refresh tokens are supported.

## 8. Security Features Implemented

| Feature | Implementation |
|---|---|
| Password hashing | BCryptPasswordEncoder |
| Authentication | AuthenticationManager |
| JWT creation | JJWT library |
| JWT validation | Signature and expiry validation |
| Stateless security | SessionCreationPolicy.STATELESS |
| Student authorization | hasRole("STUDENT") |
| Admin authorization | hasRole("ADMIN") |
| Public login | permitAll() |

CSRF protection is disabled for this stateless API because authentication is supplied through the Authorization Bearer header rather than browser cookies. Cookie-based authentication would require appropriate CSRF protection.

## 9. Conclusion

This assignment demonstrates how Spring Security and JWT can be used to protect REST APIs.

The application successfully demonstrates:
- User authentication.
- JWT generation.
- JWT signature and expiry validation.
- Stateless authentication.
- Role-based authorization.
- Unauthorized request rejection.

The implementation provides a foundation for understanding secure REST API development using Spring Boot.