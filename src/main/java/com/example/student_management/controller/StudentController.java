package com.example.student_management.controller;

import com.example.student_management.model.Student;
import com.example.student_management.service.StudentService;
import com.example.student_management.util.FileUtil;
import org.springframework.http.ResponseEntity;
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
        return service.getAll();
    }

    // FIND BY ID
    @GetMapping("/{id}")
    public ResponseEntity<Student> getById(@PathVariable int id) {
        return service.findById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // SORT ID
    @GetMapping("/sort/id")
    public List<Student> sortId() {
        return service.sortById();
    }

    // SORT CGPA
    @GetMapping("/sort/cgpa")
    public List<Student> sortCgpa() {
        return service.sortByCgpa();
    }

    // SEARCH BY DEPARTMENT
    @GetMapping("/search")
    public List<Student> searchByDepartment(@RequestParam String department) {
        return service.findByDepartment(department);
    }

    // UNIQUE DEPARTMENTS
    @GetMapping("/departments")
    public Set<String> departments() {
        return service.departments();
    }

    // STACK
    @GetMapping("/stack")
    public Stack<Student> stack() {
        return service.getStack();
    }

    @GetMapping("/stack/peek")
    public Student peek() {
        return service.peek();
    }

    @GetMapping("/stack/pop")
    public Student pop() {
        return service.pop();
    }

    // UPDATE BY ID
    @PutMapping("/{id}")
    public ResponseEntity<String> update(@PathVariable int id, @RequestBody Student s) {
        boolean updated = service.updateStudent(id, s);
        return updated
                ? ResponseEntity.ok("Student updated")
                : ResponseEntity.badRequest().body("Student not found or invalid CGPA");
    }

    // DELETE BY ID
    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable int id) {
        boolean removed = service.deleteById(id);
        return removed
                ? ResponseEntity.ok("Student deleted")
                : ResponseEntity.notFound().build();
    }

    // SAVE FILE
    @PostMapping("/save")
    public String save() {
        FileUtil.save(new ArrayList<>(service.getInternalList()));
        return "Saved to file";
    }

    // LOAD FILE & RESTORE IN-MEMORY STATE
    @GetMapping("/load")
    public ArrayList<Student> load() {
        ArrayList<Student> loaded = FileUtil.load();
        service.replaceAllFromStorage(loaded);
        return loaded;
    }
}