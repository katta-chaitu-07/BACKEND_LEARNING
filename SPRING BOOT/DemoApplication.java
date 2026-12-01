package com.chaitu.spring_practice;

import org.springframework.boot.SpringApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.boot.autoconfigure.SpringBootApplication;


@SpringBootApplication
public class DemoApplication {

    public static void main(String args[])
    {
        ApplicationContext context = SpringApplication.run(DemoApplication.class,args);

        CollageService service = context.getBean(CollageService.class);

        service.CollageInfo();

        service.DepartmentInfo();

        service.StudentInfo();
    }
}
