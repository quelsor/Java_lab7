package org.example;

import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertEquals;

class MinUniqueCharactersWordFinderTest {
    @Test
    void testEmptyString() {
        String result = MinUniqueCharactersWordFinder.find("");
        assertNull(result, "For empty string result should be null");
    }

    @Test
    void testStringWithSpaces() {
        String result1 = MinUniqueCharactersWordFinder.find(" ");
        assertNull(result1, "For string with one space result should be null");

        String result2 = MinUniqueCharactersWordFinder.find("  ");
        assertNull(result2, "For string with spaces result should be null");
    }

    @Test
    void testValidSampleCases() {
        List<String[]> testCases = Arrays.asList(
                new String[]{"test hello world deed noon", "deed"},
                new String[]{"apple banana orange pear", "banana"},
                new String[]{"aaa bbb ccc", "aaa"},
                new String[]{"one two three four", "one"},
                new String[]{"word uniqueness character", "word"},
                new String[]{"numeric word 1 1234", "1"},
                new String[]{"special characters word @#$", "@#$"},
                new String[]{"mixed characters word a8&", "a8&"}
        );

        for (String[] testCase : testCases) {
            String input = testCase[0];
            String expected = testCase[1];
            String result = MinUniqueCharactersWordFinder.find(input);
            assertEquals(expected, result, "Error for test sample: " + input);
        }
    }
}
