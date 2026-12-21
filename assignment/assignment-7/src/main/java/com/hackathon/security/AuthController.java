
package com.hackathon.security;

import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public AuthController(
            AuthenticationManager authenticationManager,
            JwtService jwtService) {

        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

    // Public login endpoint
    @PostMapping("/auth/login")
    public ResponseEntity<?> login(
            @RequestBody LoginRequest request) {

        try {
            Authentication authentication =
                    authenticationManager.authenticate(
                            new UsernamePasswordAuthenticationToken(
                                    request.username(),
                                    request.password()
                            )
                    );

            UserDetails user =
                    (UserDetails) authentication.getPrincipal();

            String token = jwtService.generateToken(user);

            return ResponseEntity.ok(
                    new LoginResponse(
                            "Login successful",
                            token
                    )
            );

        } catch (Exception e) {

            return ResponseEntity.status(401)
                    .body("Invalid username or password");
        }
    }

    // STUDENT protected endpoint
    @GetMapping("/student/profile")
    public ResponseEntity<String> studentProfile() {

        String username = SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();

        return ResponseEntity.ok(
                "Welcome " + username +
                "! Student profile accessed."
        );
    }

    // ADMIN protected endpoint
    @GetMapping("/admin/dashboard")
    public ResponseEntity<String> adminDashboard() {

        String username = SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();

        return ResponseEntity.ok(
                "Welcome " + username +
                "! Admin dashboard accessed."
        );
    }

    // Login request model
    public record LoginRequest(
            String username,
            String password
    ) {}

    // Login response model
    public record LoginResponse(
            String message,
            String token
    ) {}
}
