package com.example.student_management;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
public class StudentController {

    private List<Student> students = new ArrayList<>();
    private int idCounter = 1;

    @PostMapping("/students")
    public Student addStudent(@RequestBody Student student) {
        student.setId(idCounter++);
        students.add(student);
        return student;
    }

    @GetMapping("/students")
    public List<Student> getStudents() {
        return students;
    }

    @PutMapping("/students/{id}")
    public Student updateStudent(@PathVariable int id,
                                 @RequestBody Student updatedStudent) {
        for (Student s : students) {
            if (s.getId() == id) {
                s.setName(updatedStudent.getName());
                s.setCourse(updatedStudent.getCourse());
                return s;
            }
        }
        return null;
    }

    @DeleteMapping("/students/{id}")
    public String deleteStudent(@PathVariable int id) {
        students.removeIf(s -> s.getId() == id);
        return "Student deleted";
    }
}
