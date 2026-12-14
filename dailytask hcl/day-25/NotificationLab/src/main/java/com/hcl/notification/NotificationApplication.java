package com.hcl.notification;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.ApplicationContext;

import com.hcl.notification.service.NotificationService;
import com.hcl.notification.config.NotificationMessage;
import com.hcl.notification.service.SingletonDemo;
import com.hcl.notification.service.PrototypeDemo;
import com.hcl.notification.service.LifecycleDemo;

@SpringBootApplication
public class NotificationApplication {

    public static void main(String[] args) {
        SpringApplication.run(NotificationApplication.class, args);
    }

    @Bean
    public CommandLineRunner run(
            NotificationService notificationService,
            NotificationMessage notificationMessage,
            ApplicationContext context,
            LifecycleDemo lifecycleDemo) {

        return args -> {
            System.out.println("\n--- Notification Demo ---");
            notificationService.notifyUser();

            System.out.println("\n--- Configuration Bean Demo ---");
            System.out.println(notificationMessage.getMessage());

            System.out.println("\n--- Singleton Scope Demo ---");

            SingletonDemo obj1 = context.getBean(SingletonDemo.class);
            SingletonDemo obj2 = context.getBean(SingletonDemo.class);

            obj1.showIdentity();
            obj2.showIdentity();

            System.out.println("Are both objects same? " + (obj1 == obj2));

            System.out.println("\n--- Prototype Scope Demo ---");

            PrototypeDemo proto1 = context.getBean(PrototypeDemo.class);
            PrototypeDemo proto2 = context.getBean(PrototypeDemo.class);

            proto1.showIdentity();
            proto2.showIdentity();

            System.out.println("Are both objects same? " + (proto1 == proto2));

            System.out.println("\n--- Bean Lifecycle Demo ---");
            lifecycleDemo.performTask();

            System.out.println("\nApplication tasks completed.");
        };
    }
}