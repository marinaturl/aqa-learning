package lesson_7;

import java.math.BigInteger;

public class Factorial {
    public BigInteger calculateFactorial(int number) {
        if (number < 0) {
            throw new IllegalArgumentException();
        }
        BigInteger j = BigInteger.valueOf(1);
        for (int i = 2; i <= number; i++) {
            j = j.multiply(BigInteger.valueOf(i));
        }
        return j;
    }
}

