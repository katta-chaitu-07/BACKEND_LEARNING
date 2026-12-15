package com.chaitu.spring_practice.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "department")
public class Department {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long departmentId;


    @Column(nullable = false,unique = true)
    private String departmentName;

    public Deparment()
    {

    }

    public void setDepartmentName(String departmentName)
    {
        this.departmentName = departmentName;
    }


}
