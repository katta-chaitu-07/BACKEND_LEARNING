package com.chaitu.spring_practice.Controller;


import com.chaitu.spring_practice.Model.Student;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentController {

    @GetMapping("/student")
    public Student getStudent()
    {
        return new Student();

    }
}
