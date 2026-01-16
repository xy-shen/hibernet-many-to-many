package com.example.hibernate_many_to_many.controller;

import com.example.hibernate_many_to_many.entity.Student;
import com.example.hibernate_many_to_many.repository.StudentRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
@RequiredArgsConstructor
public class StudentController {

  private final StudentRepo studentRepo;

  @PostMapping
  public Student create(@RequestBody Student student) {
    return studentRepo.save(student);
  }

  @GetMapping
  public List<Student> getAll() {
    return studentRepo.findAll();
  }
}
