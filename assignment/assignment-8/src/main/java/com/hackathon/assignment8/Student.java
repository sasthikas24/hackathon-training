
package com.hackathon.assignment8;

/**
 * Represents a student record.
 *
 * @param id the student identifier
 * @param name the student name
 * @param marks the student's marks
 * @param grade the student's grade
 */
public record Student(
        Long id,
        String name,
        int marks,
        String grade
) {
}
