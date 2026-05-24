package com.example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/// Main Spring Boot Application
/// @SpringBootApplication :- Combines Configuration class , Auto setup , Scan packages
// Spring Boot automatically started: Embedded Web Server (Tomcat) ,DispatcherServlet (Front Controller) ,Object container(Spring Context), Auto config

@SpringBootApplication
public class StudentApiApplication {

    public static void main(String[] args) {

        /*
         * Starts:
         * - Spring Container
         * - Embedded Tomcat Server
         * - DispatcherServlet
         */
        SpringApplication.run(StudentApiApplication.class, args);
    }
}