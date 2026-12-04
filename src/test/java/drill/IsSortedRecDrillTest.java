package drill;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

class IsSortedRecDrillTest {

    private final IsSortedRecDrill solution = new IsSortedRecDrill();

    @Test
    void emptyArray() {
        assertTrue(solution.isSorted(new int[]{}));
    }

    @Test
    void singleElement() {
        assertTrue(solution.isSorted(new int[]{5}));
    }

    @Test
    void sortedArray() {
        assertTrue(solution.isSorted(new int[]{1, 2, 3, 4, 5}));
    }

    @Test
    void unsortedArray() {
        assertFalse(solution.isSorted(new int[]{1, 3, 2, 4}));
    }

    @Test
    void descendingArray() {
        assertFalse(solution.isSorted(new int[]{5, 4, 3, 2, 1}));
    }

    @Test
    void sortedArrayWithDuplicates() {
        assertTrue(solution.isSorted(new int[]{1, 1, 2, 2, 3}));
    }

    @Test
    void allElementsEqual() {
        assertTrue(solution.isSorted(new int[]{4, 4, 4, 4}));
    }

    @Test
    void sortedNegativeNumbers() {
        assertTrue(solution.isSorted(new int[]{-5, -3, -1, 0}));
    }

    @Test
    void unsortedNegativeNumbers() {
        assertFalse(solution.isSorted(new int[]{-5, -1, -3}));
    }

    @Test
    void unsortedAtLastElement() {
        assertFalse(solution.isSorted(new int[]{1, 2, 3, 4, 0}));
    }

    @Test
    void twoElementsSorted() {
        assertTrue(solution.isSorted(new int[]{1, 2}));
    }

    @Test
    void twoElementsUnsorted() {
        assertFalse(solution.isSorted(new int[]{2, 1}));
    }
}