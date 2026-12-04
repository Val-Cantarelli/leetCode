package leetCode.strings;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

class EncodeDecodeStringsTest {

    private final EncodeDecodeStrings solution = new EncodeDecodeStrings();

    private void assertRoundTrip(List<String> input) {
        assertEquals(input, solution.decode(solution.encode(input)));
    }

    @Test
    void multipleStrings() {
        assertRoundTrip(List.of("neet", "code", "love", "you"));
    }

    @Test
    void singleString() {
        assertRoundTrip(List.of("hello"));
    }

    @Test
    void emptyList() {
        assertRoundTrip(List.of());
    }

    @Test
    void singleEmptyString() {
        assertRoundTrip(List.of(""));
    }

    @Test
    void multipleEmptyStrings() {
        assertRoundTrip(List.of("", "", ""));
    }

    @Test
    void mixedEmptyAndNonEmptyStrings() {
        assertRoundTrip(List.of("", "hello", "", "world", ""));
    }

    @Test
    void specialCharacters() {
        assertRoundTrip(List.of("#", ":", "/", "a#b", "1:2"));
    }

    @Test
    void stringsContainingNumbers() {
        assertRoundTrip(List.of("123", "0", "12hello", "456"));
    }

    @Test
    void stringsWithSpaces() {
        assertRoundTrip(List.of(" ", "hello world", "  Java  "));
    }

    @Test
    void longStrings() {
        assertRoundTrip(List.of(
                "abcdefghijklmnop",
                "abcdefghijklmnopqrstuvwxyz",
                "a"
        ));
    }

    @Test
    void duplicateStrings() {
        assertRoundTrip(List.of("abc", "abc", "abc"));
    }

    @Test
    void differentListsMustHaveDifferentEncodings() {
        assertNotEquals(
                solution.encode(List.of("ab", "c")),
                solution.encode(List.of("a", "bc"))
        );
    }

    @Test
    void emptyListAndEmptyStringMustBeDistinct() {
        assertNotEquals(
                solution.encode(List.of()),
                solution.encode(List.of(""))
        );
    }
}