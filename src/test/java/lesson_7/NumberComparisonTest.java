package lesson_7;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class NumberComparisonTest {
    NumberComparison numberComparison;

    @BeforeMethod
    public void createNumberComparison() {
        numberComparison = new NumberComparison();
    }

    @DataProvider(name = "regularValues")
    public Object[][] regularData() {
        return new Object[][]{
                {15, 8, 1},
                {8, 15, -1},
                {26, 26, 0},
                {-18, -73, 1},
                {-96, -24, -1},
                {-135, 48, -1},
                {87, -32, 1}
        };
    }

    @Test(dataProvider = "regularValues",
            description = "Number comparison returns expected result")
    public void numberComparisonReturnsExpectedResult(int a, int b, int expected) {
        Assert.assertEquals(numberComparison.compare(a, b), expected);
    }


    @DataProvider(name = "boundaryValues")
    public Object[][] boundaryData() {
        return new Object[][]{
                {2147483647, -2147483648, 1},
                {-2147483648, 2147483647, -1},
                {2147483647, 2147483647, 0},
                {-2147483648, -2147483648, 0}
        };
    }

    @Test(dataProvider = "boundaryValues",
            description = "Number comparison with boundary values returns expected result")
    public void numberComparisonWithBoundaryValuesReturnsExpectedResult(int a, int b, int expected) {
        Assert.assertEquals(numberComparison.compare(a, b), expected);
    }
}
