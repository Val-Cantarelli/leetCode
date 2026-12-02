package drill;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ReverseNumberTest {

        private final ReverseNumber solution = new ReverseNumber();

        @Test
        void shouldReverseThreeDigits() {
            assertEquals(321, solution.reverseNumber(123));
        }

        @Test
        void shouldReverseFourDigits() {
            assertEquals(4321, solution.reverseNumber(1234));
        }

        @Test
        void shouldReturnSameNumberForSingleDigit() {
            assertEquals(7, solution.reverseNumber(7));
        }

        @Test
        void shouldReturnZeroForZero() {
            assertEquals(0, solution.reverseNumber(0));
        }

        @Test
        void shouldReverseNumberWithTrailingZeros() {
            assertEquals(21, solution.reverseNumber(1200));
        }

        @Test
        void shouldPreserveInternalZeros() {
            assertEquals(30201, solution.reverseNumber(10203));
        }

        @Test
        void shouldReverseNumberWithRepeatedDigits() {
            assertEquals(2211, solution.reverseNumber(1122));
        }

        @Test
        void shouldReturnSameNumberForPalindrome() {
            assertEquals(12321, solution.reverseNumber(12321));
        }

        @Test
        void shouldReversePowerOfTen() {
            assertEquals(1, solution.reverseNumber(1000));
        }
}
