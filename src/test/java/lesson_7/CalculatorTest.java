package lesson_7;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class CalculatorTest {
    Calculator calculator;

    @BeforeMethod
    public void createCalculator() {
        calculator = new Calculator();
    }

    @DataProvider(name = "additionData")
    public Object[][] additionData() {
        return new Object[][]{
                {7, 2, 9},
                {-86, -14, -100},
                {125, -25, 100},
                {-93, 21, -72},
                {0, 0, 0},
                {0, 35, 35},
                {65, 0, 65},
                {2147483647, -2147483648, -1},
                {2147483647, 1, -2147483648},
                {-2147483648, -1, 2147483647}
        };
    }

    @Test(dataProvider = "additionData",
            description = "Addition returns correct result")
    public void additionReturnsCorrectResult(int a, int b, int expected) {
        Assert.assertEquals(calculator.add(a, b), expected);
    }

    @DataProvider(name = "subtractionData")
    public Object[][] subtractionData() {
        return new Object[][]{
                {93, 21, 72},
                {5, 10, -5},
                {-64, -18, -46},
                {135, -27, 162},
                {-84, 16, -100},
                {0, 0, 0},
                {0, 46, -46},
                {79, 0, 79},
                {2147483647, -2147483648, -1},
                {-2147483648, 2147483647, 1},
                {2147483647, -1, -2147483648},
                {-2147483648, 1, 2147483647}
        };
    }

    @Test(dataProvider = "subtractionData",
            description = "Subtraction returns correct result")
    public void subtractionReturnsCorrectResult(int a, int b, int expected) {
        Assert.assertEquals(calculator.subtract(a, b), expected);
    }

    @DataProvider(name = "multiplicationData")
    public Object[][] multiplicationData() {
        return new Object[][]{
                {23, 14, 322},
                {-36, -12, 432},
                {125, -8, -1000},
                {-17, 45, -765},
                {0, 0, 0},
                {0, 63, 0},
                {92, 0, 0},
                {2147483647, 2, -2},
                {2147483647, -2147483648, -2147483648}
        };
    }

    @Test(dataProvider = "multiplicationData",
            description = "Multiplication returns correct result")
    public void multiplicationReturnsCorrectResult(int a, int b, int expected) {
        Assert.assertEquals(calculator.multiply(a, b), expected);
    }

    @DataProvider(name = "divisionData")
    public Object[][] divisionData() {
        return new Object[][]{
                {84, 4, 21},
                {13, 84, 0.1547619048},
                {-96, -23, 4.1739130435},
                {-234, 16, -14.625},
                {135, -46, -2.9347826087},
                {0, 25, 0},
                {2147483647, -2147483648, -0.9999999995},
                {-2147483648, -1, 2147483648.0}
        };
    }

    @Test(dataProvider = "divisionData",
            description = "Division returns correct result")
    public void divisionReturnsCorrectResult(int a, int b, double expected) {
        Assert.assertEquals(calculator.divide(a, b), expected, 0.000000001);
    }

    @Test(expectedExceptions = ArithmeticException.class,
            description = "Division by zero throws ArithmeticException")
    public void divisionByZeroThrowsException() {
        calculator.divide(10, 0);
    }
}

