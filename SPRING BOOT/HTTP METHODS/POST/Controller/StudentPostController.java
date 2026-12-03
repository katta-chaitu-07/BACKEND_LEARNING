package com.chaitu.spring_practice.Controller;


import com.chaitu.spring_practice.Model.Student;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class StudentPostController {

    private List<Student> std = new ArrayList<>();


    @PostMapping("/std")
    public Student addStudent(@RequestBody Student sttd)
    {

         std.add(sttd);

         return sttd;
    }

    @GetMapping("/std")
    public List<Student> displayStudent()
    {
        return std;
    }
}
