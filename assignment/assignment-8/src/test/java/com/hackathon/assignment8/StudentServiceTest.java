
package com.hackathon.assignment8;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class StudentServiceTest {

    @Mock
    private StudentRepository studentRepository;

    @Mock
    private GradeCalculator gradeCalculator;

    @InjectMocks
    private StudentService studentService;

    @Test
    void shouldCreateStudentSuccessfully() {

        when(gradeCalculator.calculateGrade(80)).thenReturn("A");

        Student savedStudent = new Student(1L, "Arun", 80, "A");

        when(studentRepository.save(any(Student.class)))
                .thenReturn(savedStudent);

        Student result = studentService.createStudent("Arun", 80);

        assertEquals("Arun", result.name());
        assertEquals("A", result.grade());

        verify(studentRepository, times(1)).save(any(Student.class));
        verify(gradeCalculator).calculateGrade(80);
    }

    @Test
    void shouldReturnStudentById() {

        Student student = new Student(1L, "Arun", 80, "A");

        when(studentRepository.findById(1L))
                .thenReturn(Optional.of(student));

        Student result = studentService.getStudentById(1L);

        assertEquals("Arun", result.name());
        verify(studentRepository).findById(1L);
    }

    @Test
    void shouldThrowExceptionWhenStudentNotFound() {

        when(studentRepository.findById(99L))
                .thenReturn(Optional.empty());

        assertThrows(
                IllegalArgumentException.class,
                () -> studentService.getStudentById(99L)
        );

        verify(studentRepository).findById(99L);
    }
}
