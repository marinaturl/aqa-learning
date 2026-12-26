package lesson_7;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.math.BigInteger;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class FactorialTest {
    Factorial factorial;

    @BeforeEach
    void createFactorial() {
        factorial = new Factorial();
    }

    @ParameterizedTest(name = "Factorial of {0} equals {1}")
    @CsvSource({
            "8, 40320",
            "0, 1",
            "1, 1",
            "2, 2",
            "13, 6227020800",
            "21, 51090942171709440000"
    })
    @DisplayName("Non-negative numbers")
    void nonNegativeFactorialReturnsCorrectResult(int number, BigInteger expected) {
        assertEquals(expected, factorial.calculateFactorial(number));
    }

    @Test
    @DisplayName("Negative number throws IllegalArgumentException")
    void negativeNumberThrowsException() {
        assertThrows(IllegalArgumentException.class,
                () -> factorial.calculateFactorial(-1));
    }
}
