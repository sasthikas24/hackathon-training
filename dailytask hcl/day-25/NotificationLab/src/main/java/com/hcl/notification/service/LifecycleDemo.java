package com.hcl.notification.service;

import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

@Component
public class LifecycleDemo {

    public LifecycleDemo() {
        System.out.println("1. LifecycleDemo object created!");
    }

    @PostConstruct
    public void init() {
        System.out.println("2. LifecycleDemo initialized!");
    }

    public void performTask() {
        System.out.println("3. LifecycleDemo is performing a task!");
    }

    @PreDestroy
    public void cleanup() {
        System.out.println("4. LifecycleDemo is being destroyed!");
    }
}