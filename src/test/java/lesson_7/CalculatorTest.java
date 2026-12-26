package lesson_7;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class CalculatorTest {
    Calculator calculator;

    @BeforeEach
    void createCalculator() {
        calculator = new Calculator();
    }

    @ParameterizedTest(name = "Addition of {0} and {1} equals {2}")
    @CsvSource({
            "7, 2, 9",
            "-86, -14, -100",
            "125, -25, 100",
            "-93, 21, -72",
            "0, 0, 0",
            "0, 35, 35",
            "65, 0, 65",
            "2147483647, -2147483648, -1",
            "2147483647, 1, -2147483648",
            "-2147483648, -1, 2147483647",
    })
    @DisplayName("Addition returns correct result")
    void additionReturnsCorrectResult(int a, int b, int expected) {
        assertEquals(expected, calculator.add(a, b));
    }

    @ParameterizedTest(name = "Subtraction of {0} and {1} equals {2}")
    @CsvSource({
            "93, 21, 72",
            "5, 10, -5",
            "-64, -18, -46",
            "135, -27, 162",
            "-84, 16, -100",
            "0, 0, 0",
            "0, 46, -46",
            "79, 0, 79",
            "2147483647, -2147483648, -1",
            "-2147483648, 2147483647, 1",
            "2147483647, -1, -2147483648",
            "-2147483648, 1, 2147483647"
    })
    @DisplayName("Subtraction returns correct result")
    void subtractionReturnsCorrectResult(int a, int b, int expected) {
        assertEquals(expected, calculator.subtract(a, b));
    }

    @ParameterizedTest(name = "Multiplication of {0} and {1} equals {2}")
    @CsvSource({
            "23, 14, 322",
            "-36, -12, 432",
            "125, -8, -1000",
            "-17, 45, -765",
            "0, 0, 0",
            "0, 63, 0",
            "92, 0, 0",
            "2147483647, 2, -2",
            "2147483647, -2147483648, -2147483648"
    })
    @DisplayName("Multiplication returns correct result")
    void multiplicationReturnsCorrectResult(int a, int b, int expected) {
        assertEquals(expected, calculator.multiply(a, b));
    }

    @ParameterizedTest(name = "Division of {0} by {1} equals {2}")
    @CsvSource({
            "84, 4, 21",
            "13, 84, 0.1547619048",
            "-96, -23, 4.1739130435",
            "-234, 16, -14.625",
            "135, -46, -2.9347826087",
            "0, 25, 0",
            "2147483647, -2147483648, -0.9999999995",
            "-2147483648, -1, 2147483648"
    })
    @DisplayName("Division returns correct result")
    void divisionReturnsCorrectResult(int a, int b, double expected) {
        assertEquals(expected, calculator.divide(a, b), 0.000000001);
    }

    @Test
    @DisplayName("Division by zero throws ArithmeticException")
    void divisionByZeroThrowsException() {
        assertThrows(ArithmeticException.class,
                () -> calculator.divide(10, 0));
    }
}
