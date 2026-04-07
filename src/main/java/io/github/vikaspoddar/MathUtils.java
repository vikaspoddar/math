package io.github.vikaspoddar;

/**
 * A simple mathematics library providing basic arithmetic operations.
 */
public class MathUtils {

    /**
     * Adds two numbers.
     * @param a first number
     * @param b second number
     * @return sum of a and b
     */
    public static double add(double a, double b) {
        return a + b;
    }

    /**
     * Subtracts two numbers.
     * @param a first number
     * @param b second number
     * @return a minus b
     */
    public static double subtract(double a, double b) {
        return a - b;
    }

    /**
     * Multiplies two numbers.
     * @param a first number
     * @param b second number
     * @return product of a and b
     */
    public static double multiply(double a, double b) {
        return a * b;
    }

    /**
     * Divides two numbers.
     * @param a dividend
     * @param b divisor
     * @return a divided by b
     * @throws IllegalArgumentException if b is zero
     */
    public static double divide(double a, double b) {
        if (b == 0) {
            throw new IllegalArgumentException("Cannot divide by zero");
        }
        return a / b;
    }

    /**
     * Calculates the power of a number.
     * @param base the base
     * @param exponent the exponent
     * @return base raised to the power of exponent
     */
    public static double power(double base, int exponent) {
        return Math.pow(base, exponent);
    }

    /**
     * Calculates the square root of a number.
     * @param a the number
     * @return square root of a
     * @throws IllegalArgumentException if a is negative
     */
    public static double sqrt(double a) {
        if (a < 0) {
            throw new IllegalArgumentException("Cannot take square root of negative number");
        }
        return Math.sqrt(a);
    }
}