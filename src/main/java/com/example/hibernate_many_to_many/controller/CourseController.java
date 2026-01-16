package com.example.hibernate_many_to_many.controller;

import com.example.hibernate_many_to_many.entity.Course;
import com.example.hibernate_many_to_many.repository.CourseRepo;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/courses")
@RequiredArgsConstructor
public class CourseController {
  private final CourseRepo courseRepo;

  @PostMapping
  public Course create(@RequestBody Course course) {
    return courseRepo.save(course);
  }

  @GetMapping
  public List<Course> getAll() {
    return courseRepo.findAll();
  }

}
