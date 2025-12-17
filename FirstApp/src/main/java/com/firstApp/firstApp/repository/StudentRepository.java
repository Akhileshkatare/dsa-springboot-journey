package com.firstApp.firstApp.repository;

import com.firstApp.firstApp.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {
}
