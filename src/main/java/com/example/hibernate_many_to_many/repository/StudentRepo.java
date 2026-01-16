package com.example.hibernate_many_to_many.repository;

import com.example.hibernate_many_to_many.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepo extends JpaRepository<Student, Long> {

}
