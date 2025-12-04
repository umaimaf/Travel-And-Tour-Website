package com.travelmate.backend.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class StartupLogger implements CommandLineRunner {

    @Override
    public void run(String... args) {
        System.out.println("===================================");
        System.out.println("   TravelMate Backend Started Successfully!  ");
        System.out.println("===================================");
        System.out.println("Homepage: http://localhost:8080/");
        System.out.println("===================================");
    }
}
