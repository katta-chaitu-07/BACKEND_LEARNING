package com.chaitu.spring_practice.repository;

import com.chaitu.spring_practice.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {

}