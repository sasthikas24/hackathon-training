
package com.hackathon.assignment8;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public final class StudentService {

    /** The repository used to store students. */
    private final StudentRepository studentRepository;

    /** The calculator used to determine student grades. */
    private final GradeCalculator gradeCalculator;

    /**
     * Creates a student service.
     *
     * @param repository student repository
     * @param calculator grade calculator
     */
    public StudentService(
            final StudentRepository repository,
            final GradeCalculator calculator
    ) {
        this.studentRepository = repository;
        this.gradeCalculator = calculator;
    }

    /**
     * Creates and saves a student.
     *
     * @param name student name
     * @param marks student marks
     * @return the created student
     * @throws IllegalArgumentException if the name is blank
     */
    public Student createStudent(final String name, final int marks) {

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException(
                    "Student name is required"
            );
        }

        final String grade = gradeCalculator.calculateGrade(marks);

        final Student student = new Student(null, name, marks, grade);

        return studentRepository.save(student);
    }

    /**
     * Gets all saved students.
     *
     * @return all saved students
     */
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    /**
     * Gets a student by identifier.
     *
     * @param id student identifier
     * @return the matching student
     * @throws IllegalArgumentException if no student has the identifier
     */
    public Student getStudentById(final Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Student not found with ID: " + id
                ));
    }
}
