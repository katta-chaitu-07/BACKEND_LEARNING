
package com.chaitu.spring_practice.service;

import com.chaitu.spring_practice.entity.Department;
import com.chaitu.spring_practice.entity.Student;
import com.chaitu.spring_practice.repository.DepartmentRepository;
import com.chaitu.spring_practice.repository.StudentRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class StudentService {

    private final DepartmentRepository departmentRepository;
    private final StudentRepository studentRepository;

    // Constructor Injection
    public StudentService(
            StudentRepository studentRepository,
            DepartmentRepository departmentRepository) {

        this.studentRepository = studentRepository;
        this.departmentRepository = departmentRepository;
    }

    // Save student
    @Transactional
    public Student saveStudent(String studentName, Long departmentId) {

        Department department = departmentRepository.findById(departmentId)
                .orElseThrow(() ->
                        new RuntimeException("Department not found"));

        Student student = new Student(studentName, department);

        return studentRepository.save(student);
    }

    // Get all students
    @Transactional(readOnly = true)
    public List<Student> getAllStudents() {

        return studentRepository.findAll();
    }

    // Get student by ID
    @Transactional(readOnly = true)
    public Student getStudentById(Long id) {

        return studentRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Student not found"));
    }

    // Check whether student exists
    @Transactional(readOnly = true)
    public boolean studentExists(Long id) {

        return studentRepository.existsById(id);
    }
}
