package lesson_7;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.math.BigInteger;

public class FactorialTest {
    Factorial factorial;

    @BeforeMethod
    public void createFactorial() {
        factorial = new Factorial();
    }

    @DataProvider(name = "validFactorialData")
    public Object[][] factorialData() {
        return new Object[][]{
                {8, BigInteger.valueOf(40320)},
                {0, BigInteger.valueOf(1)},
                {1, BigInteger.valueOf(1)},
                {2, BigInteger.valueOf(2)},
                {13, BigInteger.valueOf(6227020800L)},
                {21, new BigInteger("51090942171709440000")}
        };
    }

    @Test(dataProvider = "validFactorialData",
            description = "Factorial returns correct result for non-negative numbers")
    public void validFactorialReturnsCorrectResult(int number, BigInteger expected) {
        Assert.assertEquals(factorial.calculateFactorial(number), expected);
    }

    @Test(expectedExceptions = IllegalArgumentException.class,
            description = "Negative number throws IllegalArgumentException")
    public void negativeNumberThrowsException() {
        factorial.calculateFactorial(-1);
    }
}
