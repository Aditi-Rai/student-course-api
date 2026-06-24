package com.project.studentcourse.service;

import com.project.studentcourse.entity.Student;
import com.project.studentcourse.repository.StudentRepository;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

class StudentServiceTest {

    @Test
    void saveStudentTest() {

        StudentRepository repository =
                mock(StudentRepository.class);

        StudentService service =
                new StudentService(repository);

        Student student =
                new Student(1L,
                        "Aditi",
                        "aditi@gmail.com");

        when(repository.save(student))
                .thenReturn(student);

        service.save(student);

        verify(repository, times(1))
                .save(student);
    }
}