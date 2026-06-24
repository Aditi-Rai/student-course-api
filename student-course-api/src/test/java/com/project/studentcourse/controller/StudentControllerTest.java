package com.project.studentcourse.controller;

import com.project.studentcourse.entity.Student;
import com.project.studentcourse.service.StudentService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(StudentController.class)
class StudentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private StudentService studentService;

    @Test
    void shouldAddStudent() throws Exception {

        Student student =
                new Student(1L,
                        "Aditi",
                        "aditi@gmail.com");

        when(studentService.save(org.mockito.ArgumentMatchers.any()))
                .thenReturn(student);

        mockMvc.perform(post("/students")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                            {
                              "name":"Aditi",
                              "email":"aditi@gmail.com"
                            }
                        """))
                .andExpect(status().isOk());
    }
}