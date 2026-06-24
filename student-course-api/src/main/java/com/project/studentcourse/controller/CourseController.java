package com.project.studentcourse.controller;

import com.project.studentcourse.entity.Course;
import com.project.studentcourse.service.CourseService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/courses")
public class CourseController {

    private final CourseService service;

    public CourseController(CourseService service) {
        this.service = service;
    }

    @PostMapping
    public Course addCourse(@RequestBody Course course) {
        return service.save(course);
    }

    @GetMapping
    public List<Course> getAllCourses() {
        return service.getAll();
    }
}