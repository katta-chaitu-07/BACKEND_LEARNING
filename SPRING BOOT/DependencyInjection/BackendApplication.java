package com.chaitu.spring_practice;

import com.chaitu.spring_practice.DependencyInjection.constructor.customer;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;



@SpringBootApplication
public class BackendApplication {

    public static void main(String args[])
    {
        SpringApplication.run(BackendApplication.class);

    }

    @Bean
    CommandLineRunner run(customer cst)
    {
        return args->{

            System.out.println(cst.display());
        };
    }
}
