package com.hcl.notification.service;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import org.springframework.beans.factory.config.ConfigurableBeanFactory;

@Component
@Scope(ConfigurableBeanFactory.SCOPE_PROTOTYPE)
public class PrototypeDemo {

    public PrototypeDemo() {
        System.out.println("PrototypeDemo object created!");
    }

    public void showIdentity() {

        System.out.println(
            "Prototype Object ID: " +
            System.identityHashCode(this)
        );
    }
}