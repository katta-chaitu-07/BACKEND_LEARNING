package com.chaitu.spring_practice.repository;

import com.chaitu.spring_practice.entity.Department;

import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<Department,Long> {



}
