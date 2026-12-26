package lesson_7;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class TriangleAreaTest {
    TriangleArea triangleArea;

    @BeforeEach
    void createTriangleArea() {
        triangleArea = new TriangleArea();
    }

    @ParameterizedTest(name = "Triangle area with sides {0}, {1}, {2} equals {3}")
    @CsvSource({
            "13, 14, 15, 84",
            "12.75, 18.4, 25.1, 112.788",
            "20.5, 20.5, 20.5, 181.974",
            "10, 13, 13, 60"
    })
    @DisplayName("Positive tests: valid triangle sides")
    void positiveTriangleReturnsCorrectArea(double sideA, double sideB, double sideC, double expected) {
        assertEquals(expected, triangleArea.calculateArea(sideA, sideB, sideC), 0.001);
    }

    @ParameterizedTest(name = "Triangle area with sides {0}, {1}, {2} throws IllegalArgumentException")
    @CsvSource({
            // значение меньше 0
            "-1, 22.4, 28.6",
            // одна из сторон равна 0
            "0, 13.25, 14.5",
            "17.8, 0, 22.6",
            "10.5, 18.8, 0",
            // сумма двух сторон равна третьей
            "18.6, 42.4, 61",
            "26.2, 12.5, 13.7",
            "20.35, 36.1, 15.75",
            // сумма двух сторон меньше третьей
            "35.0, 15.25, 14.5",
            "110.8, 160.5, 39.2",
            "22.75, 17.25, 45.86"
    })
    @DisplayName("Negative tests: invalid triangle sides")
    void invalidTriangleSidesThrowIllegalArgumentException(double sideA, double sideB, double sideC) {
        assertThrows(IllegalArgumentException.class,
                () -> triangleArea.calculateArea(sideA, sideB, sideC));
    }
}
