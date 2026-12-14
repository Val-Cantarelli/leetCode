package drill;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SumArrayDrill02Test {
    private final SumArrayDrill02 solution = new SumArrayDrill02();

    @Test
    void testPositiveNumbers() {
        assertEquals(20, solution.sumArrDrill02(new int[]{2, 4, 6, 8}));
    }

    @Test
    void testMixedNumbers() {
        assertEquals(0, solution.sumArrDrill02(new int[]{-3, 5, -2}));
    }

    @Test
    void testEmptyArray() {
        assertEquals(0, solution.sumArrDrill02(new int[]{}));
    }

    @Test
    void testSingleElement() {
        assertEquals(7, solution.sumArrDrill02(new int[]{7}));
    }

    @Test
    void testNegativeNumbers() {
        assertEquals(-10, solution.sumArrDrill02(new int[]{-2, -3, -5}));
    }

    @Test
    void testAllZeros() {
        assertEquals(0, solution.sumArrDrill02(new int[]{0, 0, 0}));
    }

}