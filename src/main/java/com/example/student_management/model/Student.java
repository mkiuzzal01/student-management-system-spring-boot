package com.example.student_management.model;

import java.io.Serializable;

public class Student implements Serializable, Comparable<Student> {

    private static final long serialVersionUID = 1L;

    private int id;
    private String name;
    private String department;
    private double cgpa;

    public Student() {
    }

    public Student(int id, String name, String department, double cgpa) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.cgpa = cgpa;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

}
