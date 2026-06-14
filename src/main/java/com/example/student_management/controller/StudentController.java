package com.example.student_management.controller;

import com.example.student_management.model.Student;
import com.example.student_management.service.StudentService;
import com.example.student_management.util.FileUtil;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.Stack;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    // ADD
    @PostMapping("/add")
    public String add(@RequestBody Student s) {
        return service.addStudent(s);
    }

    // ALL
    @GetMapping("/all")
    public List<Student> all() {

}
