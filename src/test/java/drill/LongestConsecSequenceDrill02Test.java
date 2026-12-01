package drill;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LongestConsecSequenceDrill02Test {

    private final LongestConsecSequenceDrill02 solution =
            new LongestConsecSequenceDrill02();

    @Test
    void handlesEmptyArray() {
        assertEquals(0, solution.longestConsecutiveSequenceDrill02(
                new int[]{}));
    }

    @Test
    void handlesSingleElement() {
        assertEquals(1, solution.longestConsecutiveSequenceDrill02(
                new int[]{5}));
    }

    @Test
    void handlesUnsortedArray() {
        assertEquals(4, solution.longestConsecutiveSequenceDrill02(
                new int[]{100, 4, 200, 1, 3, 2}));
    }

    @Test
    void handlesDuplicates() {
        assertEquals(3, solution.longestConsecutiveSequenceDrill02(
                new int[]{1, 2, 2, 3}));
    }

    @Test
    void handlesAllDuplicates() {
        assertEquals(1, solution.longestConsecutiveSequenceDrill02(
                new int[]{5, 5, 5, 5}));
    }

    @Test
    void handlesNegativeNumbers() {
        assertEquals(4, solution.longestConsecutiveSequenceDrill02(
                new int[]{-3, -1, -2, -4}));
    }

    @Test
    void handlesSequenceAcrossZero() {
        assertEquals(5, solution.longestConsecutiveSequenceDrill02(
                new int[]{-2, 2, 0, -1, 1}));
    }

    @Test
    void handlesNoConsecutiveElements() {
        assertEquals(1, solution.longestConsecutiveSequenceDrill02(
                new int[]{10, 20, 30, 40}));
    }

    @Test
    void findsLongestAmongMultipleSequences() {
        assertEquals(5, solution.longestConsecutiveSequenceDrill02(
                new int[]{1, 2, 10, 11, 12, 13, 14, 50, 51}));
    }

    @Test
    void handlesDescendingSequence() {
        assertEquals(5, solution.longestConsecutiveSequenceDrill02(
                new int[]{5, 4, 3, 2, 1}));
    }

    @Test
    void handlesLargeGapBetweenSequences() {
        assertEquals(3, solution.longestConsecutiveSequenceDrill02(
                new int[]{-1_000_000_000, 5, 6, 7, 1_000_000_000}));
    }


    @Test
    void rejectsInterruptedSequences() {
        assertEquals(2, solution.longestConsecutiveSequenceDrill02(
                new int[]{1, 2, 4, 5}));
    }
}