package com.chaitu.spring_practice.Beans;


import org.springframework.stereotype.Component;

@Component
public class studentService {

    public String student_info()
    {
        return "Hello from the Student services classes ... ! ";
    }
}
