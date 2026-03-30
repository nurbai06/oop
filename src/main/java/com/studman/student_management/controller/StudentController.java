package com.studman.student_management.controller;

import com.studman.student_management.model.Student;
import com.studman.student_management.service.StudentService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {
    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    @GetMapping
    public List<Student> getAll() { return service.getAll(); }

    @PostMapping
    public Student create(@RequestBody Student student) { return service.save(student); }
}