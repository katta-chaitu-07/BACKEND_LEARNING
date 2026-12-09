package com.chaitu.spring_practice;

import com.chaitu.spring_practice.DependencyInjection.setter.customer_setter;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class setterInjection {

    public static void main(String args[])
    {
        SpringApplication.run(setterInjection.class);
    }

    CommandLineRunner setterInjectionRunner(customer_setter customer)
    {
        return args ->{

            customer.displayCustomer();
        };
    }

}
