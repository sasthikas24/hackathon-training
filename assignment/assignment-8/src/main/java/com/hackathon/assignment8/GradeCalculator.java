
package com.hackathon.assignment8;

import org.springframework.stereotype.Component;

@Component
public final class GradeCalculator {

    /** The maximum accepted mark. */
    private static final int MAXIMUM_MARKS = 100;

    /** The minimum mark for grade A. */
    private static final int GRADE_A_MINIMUM = 75;

    /** The minimum mark for grade C. */
    private static final int GRADE_C_MINIMUM = 50;

    /**
     * Calculates a letter grade from a mark.
     *
     * @param marks mark to grade
     * @return the calculated letter grade
     * @throws IllegalArgumentException if marks are outside the valid range
     */
    public String calculateGrade(final int marks) {

        if (marks < 0 || marks > MAXIMUM_MARKS) {
            throw new IllegalArgumentException(
                    "Marks must be between 0 and 100"
            );
        }

        if (marks >= GRADE_A_MINIMUM) {
            return "A";
        } else if (marks >= GRADE_C_MINIMUM) {
            return "C";
        } else {
            return "F";
        }
    }
}
