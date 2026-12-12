
package com.chaitu.spring_practice.Hibernate_jpa_orm;

import jakarta.persistence.*;

@Entity
@Table(name = "students")
public class StudentEntity {

    @Id
    private String collagePin;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String email;

    public enum Department {
        CSE,
        AIML,
        ECE,
        IT,
        MECH
    }

    @Enumerated(EnumType.STRING)
    private Department department;

    @Column(nullable = false)
    private int age;

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getCollagePin() {
        return collagePin;
    }

    public void setCollagePin(String collagePin) {
        this.collagePin = collagePin;
    }
}
