package com.studman.student_management.service;

import com.studman.student_management.model.Student;
import com.studman.student_management.repository.StudentRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class StudentService {
    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    public List<Student> getAll() { return repository.findAll(); }
    public Student save(Student s) { return repository.save(s); }
}