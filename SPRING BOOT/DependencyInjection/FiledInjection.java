package com.chaitu.spring_practice;

import com.chaitu.spring_practice.DependencyInjection.field.Customer_field;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class FiledInjection {

    public static void main(String args[])
    {
        SpringApplication.run(FiledInjection.class);
    }

    @Bean
    CommandLineRunner FiledInjectionRunner(Customer_field cst)
    {
        return args ->{

            System.out.println(cst.getDetails());
        };
    }
}
