package com.project.studentcourse.controller;

import com.project.studentcourse.entity.Registration;
import com.project.studentcourse.service.RegistrationService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/registrations")
public class RegistrationController {

    private final RegistrationService service;

    public RegistrationController(RegistrationService service) {
        this.service = service;
    }

    @PostMapping
    public Registration register(@RequestBody Registration registration) {
        return service.register(registration);
    }

    @GetMapping("/course/{courseId}")
    public List<Registration> getStudentsByCourse(
            @PathVariable Long courseId) {
        return service.getStudentsByCourse(courseId);
    }
}