package com.netflix.ankitdj;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class AnkitDjApplication {

    public static void main(String[] args) {

        System.out.println("DJ-application is running....");
        SpringApplication.run(AnkitDjApplication.class, args);
    }

}
