# Student Management System (Spring Boot)

RESTful Java 17 Spring Boot `4.0.6` API demonstrating collections (`ArrayList`, `Stack`, `Set`), `Comparable`/`Comparator` sorting, and binary serialization (`students.dat`).

## Architecture
- `StudentController` (`/students/*`) & `TestController` (`/`, `/health`)
- `StudentService` managing in-memory student records, recent-3 stack, ID/CGPA sorting, and department filtering
- `FileUtil` handling object serialization persistence to `students.dat`
