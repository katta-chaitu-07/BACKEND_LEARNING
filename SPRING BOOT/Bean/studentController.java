package com.chaitu.spring_practice.Beans;


import org.springframework.stereotype.Component;
import com.chaitu.spring_practice.Beans.studentService;

@Component
public class studentController {

    private final studentService service;

    public studentController(studentService service)
    {
        this.service = service;
    }

    public void controller()
    {
        System.out.println(service.student_info());
    }

}
