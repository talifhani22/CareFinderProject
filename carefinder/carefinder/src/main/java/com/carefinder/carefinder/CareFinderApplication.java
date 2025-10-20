package com.carefinder.carefinder;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.carefinder")
public class CareFinderApplication {

    public static void main(String[] args) {
        SpringApplication.run(CareFinderApplication.class, args);
    }
}
