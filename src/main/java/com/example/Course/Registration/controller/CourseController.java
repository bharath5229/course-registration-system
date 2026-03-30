package com.example.Course.Registration.controller;

import com.example.Course.Registration.model.Course;
import com.example.Course.Registration.model.Student;

import com.example.Course.Registration.repository.CourseRepository;
import com.example.Course.Registration.repository.StudentRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import java.util.List;

@RestController
@RequestMapping("/api")
public class CourseController {

    @Autowired
    private CourseRepository courseRepo;

    @Autowired
    private StudentRepository studentRepo;

    // Get all courses
    @GetMapping("/courses")
    public List<Course> getCourses() {
        return courseRepo.findAll();
    }

    // Register student
    @PostMapping("/courses")
    public Course addCourse(@RequestBody Course course) {
        return courseRepo.save(course);
    }
    @PostMapping("/register")
    public Student registerStudent(@RequestBody Student student) {
        return studentRepo.save(student);
    }

    // Get students by course
    @GetMapping("/courses/{id}/students")
    public List<Student> getStudents(@PathVariable Long id) {
        return studentRepo.findByCourseId(id);
    }
}