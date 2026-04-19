package com.twg.springcloud;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class PatientregistrationApplication {

    public static void main(String[] args) {
        SpringApplication.run(PatientregistrationApplication.class, args);
    }

}

/*
 @SpringBootApplication
This annotation starts and configures your entire Spring Boot application.
It actually combines 3 annotations:
1️⃣ @Configuration
Marks this class as a configuration class.
2️⃣ @EnableAutoConfiguration
Spring Boot automatically configures things like:
Tomcat
Database
Spring MVC
3️⃣ @ComponentScan
Spring scans packages to find:
@RestController
@Service
@Repository
Telugu simple ga:
Ee annotation Spring Boot ki cheptundi — application start cheyyi, 
components scan cheyyi, automatic configuration set cheyyi.


 */
