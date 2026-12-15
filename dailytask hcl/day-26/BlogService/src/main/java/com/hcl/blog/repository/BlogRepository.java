package com.hcl.blog.repository;

import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class BlogRepository {

    public List<String> findAllPosts() {

        return List.of(
                "Introduction to Spring Boot",
                "Understanding Java",
                "Building a Blog Platform"
        );
    }
}