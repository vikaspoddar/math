package io.github.vikaspoddar;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MathUtilsTest {

    @Test
    public void testAdd() {
        assertEquals(5.0, MathUtils.add(2.0, 3.0));
        assertEquals(0.0, MathUtils.add(-1.0, 1.0));
    }

    @Test
    public void testSubtract() {
        assertEquals(1.0, MathUtils.subtract(3.0, 2.0));
        assertEquals(-2.0, MathUtils.subtract(1.0, 3.0));
    }

    @Test
    public void testMultiply() {
        assertEquals(6.0, MathUtils.multiply(2.0, 3.0));
        assertEquals(0.0, MathUtils.multiply(0.0, 5.0));
    }

    @Test
    public void testDivide() {
        assertEquals(2.0, MathUtils.divide(6.0, 3.0));
        assertThrows(IllegalArgumentException.class, () -> MathUtils.divide(1.0, 0.0));
    }

    @Test
    public void testPower() {
        assertEquals(8.0, MathUtils.power(2.0, 3));
        assertEquals(1.0, MathUtils.power(5.0, 0));
    }

    @Test
    public void testSqrt() {
        assertEquals(3.0, MathUtils.sqrt(9.0));
        assertThrows(IllegalArgumentException.class, () -> MathUtils.sqrt(-1.0));
    }
}