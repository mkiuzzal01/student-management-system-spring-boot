package com.example.student_management;

import com.example.student_management.model.Student;
import com.example.student_management.service.StudentService;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class StudentManagementApplicationTests {

    @Test
    void contextLoads() {
    }

    @Test
    void rejectsDuplicateAndInvalidCgpaStudents() {
        StudentService service = new StudentService();
        assertEquals("Student added", service.addStudent(new Student(101, "Alice", "CSE", 3.8)));
        assertTrue(service.addStudent(new Student(101, "Dup", "CSE", 3.5)).contains("already exists"));
        assertTrue(service.addStudent(new Student(102, "Bad", "EEE", 4.5)).contains("CGPA"));
    }
}
