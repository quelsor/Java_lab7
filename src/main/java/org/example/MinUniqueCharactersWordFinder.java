package org.example;

import java.util.Arrays;
import java.util.Comparator;

public class MinUniqueCharactersWordFinder {
    public static String find(String input) {
        if (input == null) {
            return null;
        }

        String[] words = splitIntoWords(input);
        if (words.length == 1 && words[0].isEmpty()) {
            return null;
        }

        return Arrays.stream(splitIntoWords(input))
                .min(Comparator.comparingLong(word -> word.chars().distinct().count()))
                .orElse(null);
    }

    private static String[] splitIntoWords(String input) {
        return input.split("\\s+");
    }
}
