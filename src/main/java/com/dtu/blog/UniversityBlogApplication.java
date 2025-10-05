package com.dtu.blog;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
public class UniversityBlogApplication {
    
    public static void main(String[] args) {
        SpringApplication.run(UniversityBlogApplication.class, args);
        System.out.println("==============================================");
        System.out.println("DTU University Blog Application by Smeet Patel Started!");
        System.out.println("Access the application at: http://localhost:8080");
        System.out.println("==============================================");
    }
}
