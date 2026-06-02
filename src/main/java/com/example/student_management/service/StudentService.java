package com.example.student_management.service;

import com.example.student_management.model.Student;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class StudentService {

    private final ArrayList<Student> students = new ArrayList<>();
    private final Stack<Student> stack = new Stack<>();

    // ADD STUDENT
    public String addStudent(Student s) {
        students.add(s);

        stack.push(s);

        // keep only last 3 students
        if (stack.size() > 3) {
            stack.remove(0);
        }

        return "Student added";
    }


}
