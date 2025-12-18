package com.firstApp.firstApp.controller;

import com.firstApp.firstApp.entity.Student;
import com.firstApp.firstApp.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentRepository repo;

    // Existing endpoint
    @GetMapping
    public List<Student> getStudents() {
        return repo.findAll();
    }

    @GetMapping("/hello")
    public String hello() {
        return "Day 1 started 🚀";
    }

    // New formatted endpoint
    @GetMapping("/formatted")
    public String getStudentsFormatted() {
        List<Student> students = repo.findAll();
        StringBuilder sb = new StringBuilder();
        for (Student s : students) {
            sb.append("Id: ").append(s.getId())
                    .append(", Name: ").append(s.getName())
                    .append("\n");
        }
        return sb.toString();
    }
}
