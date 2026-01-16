package com.example.hibernate_many_to_many.controller;

import com.example.hibernate_many_to_many.entity.Student;
import com.example.hibernate_many_to_many.service.EnrollService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/enroll")
@RequiredArgsConstructor
public class EnrollController {
  private final EnrollService enrollService;

  @PostMapping
  public Student enroll(@RequestParam Long studentId, @RequestParam Long courseId) {
    return enrollService.enroll(studentId, courseId);
  }
}
