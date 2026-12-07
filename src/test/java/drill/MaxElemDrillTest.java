package drill;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class MaxElemDrillTest {

    private final MaxElemDrill solution = new MaxElemDrill();

    @Test
    void testMixedElements() {
        assertEquals(9, solution.findMax(new int[]{3, 7, 2, 9, 4}));
    }

    @Test
    void testAllNegativeElements() {
        assertEquals(-3, solution.findMax(new int[]{-8, -3, -12, -5}));
    }

    @Test
    void testSingleElement() {
        assertEquals(6, solution.findMax(new int[]{6}));
    }

    @Test
    void testSingleNegativeElement() {
        assertEquals(-7, solution.findMax(new int[]{-7}));
    }

    @Test
    void testAllEqualElements() {
        assertEquals(4, solution.findMax(new int[]{4, 4, 4}));
    }

    @Test
    void testMaximumAtBeginning() {
        assertEquals(10, solution.findMax(new int[]{10, 3, 5, 2}));
    }

    @Test
    void testMaximumAtEnd() {
        assertEquals(10, solution.findMax(new int[]{2, 3, 5, 10}));
    }

    @Test
    void testDuplicateMaximum() {
        assertEquals(8, solution.findMax(new int[]{2, 8, 3, 8, 1}));
    }

    @Test
    void testZeroAsMaximum() {
        assertEquals(0, solution.findMax(new int[]{-5, 0, -3}));
    }

    @Test
    void testIntegerLimits() {
        assertEquals(Integer.MAX_VALUE,
                solution.findMax(new int[]{
                        Integer.MIN_VALUE, 0, Integer.MAX_VALUE
                }));
    }

    @Test
    void testMinimumIntegerOnly() {
        assertEquals(Integer.MIN_VALUE,
                solution.findMax(new int[]{Integer.MIN_VALUE}));
    }
}