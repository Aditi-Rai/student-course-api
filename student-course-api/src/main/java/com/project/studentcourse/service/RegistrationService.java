package com.project.studentcourse.service;

import com.project.studentcourse.entity.Registration;
import com.project.studentcourse.repository.RegistrationRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RegistrationService {

    private final RegistrationRepository repository;

    public RegistrationService(RegistrationRepository repository) {
        this.repository = repository;
    }

    public Registration register(Registration registration) {
        return repository.save(registration);
    }

    public List<Registration> getStudentsByCourse(Long courseId) {
        return repository.findByCourseId(courseId);
    }
}