
package com.hackathon.assignment8;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public final class StudentController {

    /** The service used to manage students. */
    private final StudentService studentService;

    /**
     * Creates a student controller.
     *
     * @param service student service
     */
    public StudentController(final StudentService service) {
        this.studentService = service;
    }

    /**
     * Creates a student through the REST API.
     *
     * @param request student creation request
     * @return the created student
     */
    @PostMapping
    public ResponseEntity<Student> createStudent(
            @RequestBody final StudentRequest request
    ) {
        final Student student = studentService.createStudent(
                request.name(),
                request.marks()
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(student);
    }

    /**
     * Gets all students through the REST API.
     *
     * @return all students
     */
    @GetMapping
    public ResponseEntity<List<Student>> getAllStudents() {
        return ResponseEntity.ok(studentService.getAllStudents());
    }

    /**
     * Gets a student by identifier through the REST API.
     *
     * @param id student identifier
     * @return the matching student
     */
    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudentById(
            @PathVariable final Long id
    ) {
        return ResponseEntity.ok(studentService.getStudentById(id));
    }

    /**
     * Request data for creating a student.
     *
     * @param name student name
     * @param marks student marks
     */
    public record StudentRequest(String name, int marks) {
    }
}
