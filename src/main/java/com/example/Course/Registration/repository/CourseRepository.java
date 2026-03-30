package com.example.Course.Registration.repository;

import com.example.Course.Registration.model.Course;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepository extends JpaRepository<Course, Long> {

}