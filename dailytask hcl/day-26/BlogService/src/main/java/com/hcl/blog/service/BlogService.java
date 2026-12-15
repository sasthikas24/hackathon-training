package com.hcl.blog.service;

import com.hcl.blog.config.AppProperties;
import com.hcl.blog.repository.BlogRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BlogService {

    private final BlogRepository blogRepository;
    private final AppProperties appProperties;

    public BlogService(
            BlogRepository blogRepository,
            AppProperties appProperties) {

        this.blogRepository = blogRepository;
        this.appProperties = appProperties;
    }

    public List<String> getAllPosts() {

        return blogRepository.findAllPosts();
    }

    public String getApplicationDetails() {

        return "Application: " + appProperties.getName()
                + "\nMessage: " + appProperties.getMessage()
                + "\nMaximum Posts: " + appProperties.getMaxPosts();
    }
}