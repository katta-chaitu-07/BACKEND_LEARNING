package com.chaitu.spring_practice.Controller;
import com.chaitu.spring_practice.Model.Student;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class StudentGetController {

    private List<Student> std = new ArrayList<>();

    public StudentGetController(){
        std.add(new Student("Chaitu",1,"chaitu@gmail.com"));

        std.add(new Student("Ravi",2,"ravi@gmail.com"));

        std.add(new Student("Abhinav",3,"abhi@gmail.com"));
    }

    @GetMapping("/student")
    public List<Student> getStudents()
    {
        return std;
    }

    @GetMapping("/student/{id}")
    public Student getStudentId(@PathVariable int id)
    {
        for(Student stdd : std)
        {
            if(stdd.getId() == id)
            {
                return stdd;
            }
        }

        return null;
    }

}
