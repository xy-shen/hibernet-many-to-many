package com.example.hibernate_many_to_many.repository;

import com.example.hibernate_many_to_many.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepo extends JpaRepository<Course, Long> {

}
