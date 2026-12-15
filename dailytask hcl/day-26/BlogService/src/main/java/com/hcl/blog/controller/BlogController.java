package com.hcl.blog.controller;

import com.hcl.blog.service.BlogService;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/blog")
public class BlogController {

    private final BlogService blogService;

    public BlogController(BlogService blogService) {

        this.blogService = blogService;
    }

    @GetMapping("/posts")
    public List<String> getPosts() {

        return blogService.getAllPosts();
    }

    @GetMapping("/info")
    public String getApplicationInfo() {

        return blogService.getApplicationDetails();
    }
}