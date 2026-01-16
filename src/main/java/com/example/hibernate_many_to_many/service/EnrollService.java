package com.example.hibernate_many_to_many.service;

import com.example.hibernate_many_to_many.entity.Course;
import com.example.hibernate_many_to_many.entity.Student;
import com.example.hibernate_many_to_many.repository.CourseRepo;
import com.example.hibernate_many_to_many.repository.StudentRepo;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class EnrollService {

  private final StudentRepo studentRepo;
  private final CourseRepo courseRepo;

  @Transactional
  public Student enroll(Long studentId, Long courseId) {
    Student s = studentRepo.findById(studentId)
        .orElseThrow(() -> new EntityNotFoundException("Student not found: " + studentId));
    Course c = courseRepo.findById(courseId)
        .orElseThrow(() -> new EntityNotFoundException("Course not found: " + courseId));

    s.enroll(c);
    return studentRepo.save(s);
  }
}
