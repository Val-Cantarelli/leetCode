package drill;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class IsPalindromeDrill01Test {
    private final IsPalindromeDrill01 solution =
            new IsPalindromeDrill01();

    @Test
    void acceptsEmptyString(){
        assertTrue(solution.isPalindromeDrill01(""));
    }

    @Test
    void acceptsSingleCharacter() {
        assertTrue(solution.isPalindromeDrill01("a"));
    }

    @Test
    void rejectsTwoDifferentCharacters(){
        assertFalse(solution.isPalindromeDrill01("ab"));
    }
    @Test
    void acceptsMixedCaseCharacters(){
        assertTrue(solution.isPalindromeDrill01("Aa"));
    }

    @Test
    void acceptsEvenAndOddLengthPalindromes() {
        assertTrue(solution.isPalindromeDrill01("abba"));
        assertTrue(solution.isPalindromeDrill01("radar"));
    }

    @Test
    void ignoresCaseSpacesAndPunctuation() {
        assertTrue(solution.isPalindromeDrill01(
                "A man, a plan, a canal: Panama"));
    }

    @Test
    void skipsMultipleSymbolsOnTheRight() {
        assertTrue(solution.isPalindromeDrill01("aa.,!?"));
    }

    @Test
    void skipsMultipleSymbolsOnTheLeft() {
        assertTrue(solution.isPalindromeDrill01("!?.,aa"));
    }

    @Test
    void acceptsOnlySymbols() {
        assertTrue(solution.isPalindromeDrill01(" .,!? "));
    }

    @Test
    void includesDigitsInComparison() {
        assertTrue(solution.isPalindromeDrill01("1aA1"));
        assertFalse(solution.isPalindromeDrill01("0P"));
    }

    @Test
    void rejectsMismatchInsideString() {
        assertFalse(solution.isPalindromeDrill01("abca"));
    }

}