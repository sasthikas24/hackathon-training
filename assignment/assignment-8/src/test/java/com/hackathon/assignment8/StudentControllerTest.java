
package com.hackathon.assignment8;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(StudentController.class)
class StudentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private StudentService studentService;

    @Test
    void shouldCreateStudentThroughRestEndpoint() throws Exception {

        Student student = new Student(1L, "Arun", 80, "A");

        when(studentService.createStudent("Arun", 80))
                .thenReturn(student);

        mockMvc.perform(post("/api/students")
                        .contentType("application/json")
                        .content("""
                                {
                                    "name": "Arun",
                                    "marks": 80
                                }
                                """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("Arun"))
                .andExpect(jsonPath("$.grade").value("A"));
    }
}
