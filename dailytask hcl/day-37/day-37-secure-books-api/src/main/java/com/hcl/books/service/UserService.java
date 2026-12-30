package com.hcl.books.service;

import com.hcl.books.dto.RegisterRequest;
import com.hcl.books.model.AppUser;
import com.hcl.books.repository.AppUserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserService {
    private final AppUserRepository repository;
    private final PasswordEncoder passwordEncoder;

    public UserService(AppUserRepository repository, PasswordEncoder passwordEncoder) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public AppUser register(RegisterRequest request) {
        if (repository.existsByUsername(request.username())) {
            throw new IllegalArgumentException("Username already exists");
        }
        return repository.save(new AppUser(
                request.username(),
                passwordEncoder.encode(request.password()),
                "USER"
        ));
    }
}
