package com.myproject;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class EmailToTaskConverterApplication {

    public static void main(String[] args) {
        SpringApplication.run(EmailToTaskConverterApplication.class, args);
    }

}
