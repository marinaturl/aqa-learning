package lesson_7;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class TriangleAreaTest {
    TriangleArea triangleArea;

    @BeforeMethod
    public void createTriangleArea() {
        triangleArea = new TriangleArea();
    }

    @DataProvider(name = "positiveTriangleData")
    public Object[][] positiveTriangleData() {
        return new Object[][]{
                {13, 14, 15, 84},
                {12.75, 18.4, 25.1, 112.788},
                {20.5, 20.5, 20.5, 181.974},
                {10, 13, 13, 60}
        };
    }

    @Test(dataProvider = "positiveTriangleData",
            description = "Positive tests: valid triangle sides")
    public void positiveTriangleReturnsCorrectArea(double sideA, double sideB, double sideC, double expected) {
        Assert.assertEquals(triangleArea.calculateArea(sideA, sideB, sideC), expected, 0.001);
    }

    @DataProvider(name = "negativeTriangleData")
    public Object[][] negativeTriangleData() {
        return new Object[][]{
                // значение меньше 0
                {-1, 22.4, 28.6},
                // одна из сторон равна 0
                {0, 13.25, 14.5},
                {17.8, 0, 22.6},
                {10.5, 18.8, 0},
                // сумма двух сторон равна третьей
                {18.6, 42.4, 61},
                {26.2, 12.5, 13.7},
                {20.35, 36.1, 15.75},
                // сумма двух сторон меньше третьей
                {35.0, 15.25, 14.5},
                {110.8, 160.5, 39.2},
                {22.75, 17.25, 45.86}
        };
    }

    @Test(dataProvider = "negativeTriangleData",
            expectedExceptions = IllegalArgumentException.class,
            description = "Negative tests: invalid triangle sides")
    public void invalidTriangleSidesThrowIllegalArgumentException(double sideA, double sideB, double sideC) {
        triangleArea.calculateArea(sideA, sideB, sideC);
    }
}

