package com.studman.student_management.repository;

import com.studman.student_management.model.Student; // Fix this import too!
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> { }