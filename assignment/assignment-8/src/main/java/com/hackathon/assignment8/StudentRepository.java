
package com.hackathon.assignment8;

import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public final class StudentRepository {

    /** The in-memory student data. */
    private final Map<Long, Student> students = new ConcurrentHashMap<>();

    /** The identifier generator for new students. */
    private final AtomicLong idGenerator = new AtomicLong(1);

    /**
     * Saves a student and assigns an identifier when needed.
     *
     * @param student student to save
     * @return the saved student
     */
    public Student save(final Student student) {
        final Long id = student.id() == null
                ? idGenerator.getAndIncrement()
                : student.id();

        final Student savedStudent = new Student(
                id,
                student.name(),
                student.marks(),
                student.grade()
        );

        students.put(id, savedStudent);
        return savedStudent;
    }

    /**
     * Finds all saved students.
     *
     * @return all saved students
     */
    public List<Student> findAll() {
        return new ArrayList<>(students.values());
    }

    /**
     * Finds a student by identifier.
     *
     * @param id student identifier
     * @return the matching student, or empty when no match exists
     */
    public Optional<Student> findById(final Long id) {
        return Optional.ofNullable(students.get(id));
    }
}
