package com.hcl.notification.service;

import org.springframework.stereotype.Component;

@Component
public class SingletonDemo {

    public SingletonDemo() {
        System.out.println("SingletonDemo object created!");
    }

    public void showIdentity() {

        System.out.println(
            "Singleton Object ID: " +
            System.identityHashCode(this)
        );

    }
}