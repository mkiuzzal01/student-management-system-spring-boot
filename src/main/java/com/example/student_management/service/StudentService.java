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
        if (s == null) {
            throw new IllegalArgumentException("Student payload must not be null");
        }
        if (s.getCgpa() < 0.0 || s.getCgpa() > 4.0) {
            return "CGPA must be between 0.0 and 4.0";
        }
        if (findById(s.getId()).isPresent()) {
            return "Student with ID " + s.getId() + " already exists";
        }
        students.add(s);

        stack.push(s);

        // keep only last 3 students
        if (stack.size() > 3) {
            stack.remove(0);
        }

        return "Student added";
    }

    // VIEW ALL (Iterator required)
    public List<Student> getAll() {
        List<Student> list = new ArrayList<>();
        Iterator<Student> it = students.iterator();

        while (it.hasNext()) {
            list.add(it.next());
        }
        return list;
    }

    // SORT BY ID (Comparable)
    public List<Student> sortById() {
        List<Student> list = new ArrayList<>(students);
        Collections.sort(list);
        return list;
    }

    // SORT BY CGPA (Comparator)
    public List<Student> sortByCgpa() {
        List<Student> list = new ArrayList<>(students);

        list.sort((a, b) ->
                Double.compare(b.getCgpa(), a.getCgpa()));

        return list;
    }

    // UNIQUE DEPARTMENTS (Set)
    public List<Student> findByDepartment(String department) {
        if (department == null || department.isBlank()) {
            return List.of();
        }
        return students.stream()
                .filter(s -> department.equalsIgnoreCase(s.getDepartment()))
                .toList();
    }

    public Set<String> departments() {
        Set<String> set = new HashSet<>();
        for (Student s : students) {
            if (s.getDepartment() != null && !s.getDepartment().isBlank()) {
                set.add(s.getDepartment());
            }
        }
        return set;
    }

    // STACK OPERATIONS
    public Stack<Student> getStack() {
        return stack;
    }

    public Student peek() {
        return stack.isEmpty() ? null : stack.peek();
    }

    public Student pop() {
        return stack.isEmpty() ? null : stack.pop();
    }

    public boolean updateStudent(int id, Student updated) {
        Optional<Student> existingOpt = findById(id);
        if (existingOpt.isEmpty() || updated == null) {
            return false;
        }
        if (updated.getCgpa() < 0.0 || updated.getCgpa() > 4.0) {
            return false;
        }
        Student existing = existingOpt.get();
        existing.setName(updated.getName());
        existing.setDepartment(updated.getDepartment());
        existing.setCgpa(updated.getCgpa());
        return true;
    }

    public boolean deleteById(int id) {
        boolean removed = students.removeIf(s -> s.getId() == id);
        if (removed) {
            stack.removeIf(s -> s.getId() == id);
        }
        return removed;
    }

    public Optional<Student> findById(int id) {
        return students.stream().filter(s -> s.getId() == id).findFirst();
    }

    public int replaceAllFromStorage(List<Student> loaded) {
        students.clear();
        stack.clear();
        if (loaded != null) {
            loaded.forEach(this::addStudent);
        }
        return students.size();
    }

    public List<Student> getInternalList() {
        return students;
    }
}