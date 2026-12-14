package lesson_7;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class NumberComparisonTest {
    NumberComparison numberComparison;

    @BeforeEach
    void createNumberComparison() {
        numberComparison = new NumberComparison();
    }

    @ParameterizedTest(name = "Comparison of {0} and {1} returns {2}")
    @CsvSource({
            "15, 8, 1",
            "8, 15, -1",
            "26, 26, 0",
            "-18, -73, 1",
            "-96, -24, -1",
            "-135, 48, -1",
            "87, -32, 1"
    })
    @DisplayName("Basic number comparison")
    void numberComparisonReturnsExpectedResult(int a, int b, int expected) {
        assertEquals(expected, numberComparison.compare(a, b));
    }

    @ParameterizedTest(name = "Comparison of boundary values {0} and {1} returns {2}")
    @CsvSource({
            "2147483647, -2147483648, 1",
            "-2147483648, 2147483647, -1",
            "2147483647, 2147483647, 0",
            "-2147483648, -2147483648, 0"
    })
    @DisplayName("Boundary value comparison")
    void numberComparisonWithBoundaryValuesReturnsExpectedResult(int a, int b, int expected) {
        assertEquals(expected, numberComparison.compare(a, b));
    }
}
