package drill;

import drill.ReverseNumberDrill01;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ReverseNumberDrill01Test {

    private final ReverseNumberDrill01 drill = new ReverseNumberDrill01();

    @Test
    void reversesMultipleDigits() {
        assertEquals(4321, drill.reverseNumber(1234));
    }

    @Test
    void handlesSingleDigit() {
        assertEquals(7, drill.reverseNumber(7));
    }

    @Test
    void handlesZero() {
        assertEquals(0, drill.reverseNumber(0));
    }

    @Test
    void handlesTrailingZero() {
        assertEquals(21, drill.reverseNumber(120));
    }

    @Test
    void handlesMultipleTrailingZeros() {
        assertEquals(1, drill.reverseNumber(1000));
    }

    @Test
    void handlesInternalZeros() {
        assertEquals(2001, drill.reverseNumber(1002));
    }

    @Test
    void handlesRepeatedDigits() {
        assertEquals(2222, drill.reverseNumber(2222));
    }

    @Test
    void handlesPalindrome() {
        assertEquals(12321, drill.reverseNumber(12321));
    }

    @Test
    void handlesLargeNumber() {
        assertEquals(987654321, drill.reverseNumber(123456789));
    }

    @Test
    void handlesNine() {
        assertEquals(9, drill.reverseNumber(9));
    }

    @Test
    void handlesNumberStartingWithNine() {
        assertEquals(29, drill.reverseNumber(92));
    }
}