package com.project.studentcourse.repository;

import com.project.studentcourse.entity.Registration;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RegistrationRepository extends JpaRepository<Registration, Long> {

    List<Registration> findByCourseId(Long courseId);
}