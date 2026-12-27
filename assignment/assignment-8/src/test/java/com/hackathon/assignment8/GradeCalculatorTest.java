
package com.hackathon.assignment8;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class GradeCalculatorTest {

    private final GradeCalculator calculator = new GradeCalculator();

    @ParameterizedTest
    @CsvSource({
            "0, F",
            "49, F",
            "50, C",
            "74, C",
            "75, A",
            "100, A"
    })
    void shouldCalculateCorrectGrade(
            final int marks,
            final String expectedGrade
    ) {
        assertEquals(expectedGrade, calculator.calculateGrade(marks));
    }

    @Test
    void shouldRejectInvalidMarks() {
        assertThrows(
                IllegalArgumentException.class,
                () -> calculator.calculateGrade(101)
        );
    }
}
