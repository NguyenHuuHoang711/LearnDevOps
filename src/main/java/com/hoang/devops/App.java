package com.hoang.devops;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * DevOps Application with MySQL and REST API
 *
 */

@SpringBootApplication
public class App 
{
    public static void main(String[] args) {
        DatabaseConnection.testConnection();
        
        SpringApplication.run(App.class, args);
    }
}
