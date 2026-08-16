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
    @Test
    void sortsStudentsByIdAndDescendingCgpa() {
        StudentService service = new StudentService();
        service.addStudent(new Student(20, "Bob", "EEE", 3.4));
        service.addStudent(new Student(10, "Carol", "CSE", 3.9));
        List<Student> byId = service.sortById();
        assertEquals(10, byId.get(0).getId());
        List<Student> byCgpa = service.sortByCgpa();
        assertEquals(3.9, byCgpa.get(0).getCgpa());
    }
    @Test
    void maintainsMaxThreeItemsOnRecentStackAndUniqueDepartments() {
        StudentService service = new StudentService();
        service.addStudent(new Student(1, "A", "CSE", 3.5));
        service.addStudent(new Student(2, "B", "CSE", 3.6));
        service.addStudent(new Student(3, "C", "EEE", 3.7));
        service.addStudent(new Student(4, "D", "Law", 3.8));
        assertEquals(3, service.getStack().size());
        assertEquals(4, service.peek().getId());
        assertEquals(Set.of("CSE", "EEE", "Law"), service.departments());
    }
    @Test
    void supportsUpdateAndDeleteById() {
        StudentService service = new StudentService();
        service.addStudent(new Student(5, "Tariq", "CSE", 3.2));
        assertTrue(service.updateStudent(5, new Student(5, "Tariq Updated", "SE", 3.7)));
        assertEquals("SE", service.findById(5).orElseThrow().getDepartment());
        assertTrue(service.deleteById(5));
        assertTrue(service.findById(5).isEmpty());
    }
}
