package org.example;

public class ReverseLetter {
    public static String reverseLetter(String input) {
        if (input == null) {
            throw new IllegalArgumentException("Строка не должна быть null!");
        }

        if (input.isBlank()) {
            return "";
        }

        if (input.length() == 1) {
            return input;
        }

        if (!input.matches(".*\\p{L}.*")) {
            return input;
        }

        char[] inputAsChars = input.toCharArray();
        int left = 0;
        int right = inputAsChars.length - 1;

        while (left < right) {
            if (Character.isLetter(inputAsChars[left]) && Character.isLetter(inputAsChars[right])) {
                char tmp = inputAsChars[left];
                inputAsChars[left] = inputAsChars[right];
                inputAsChars[right] = tmp;
                ++left;
                --right;
            } else if (Character.isLetter(inputAsChars[left])) {
                --right;
            } else {
                ++left;
            }
        }

        return new String(inputAsChars);
    }
}
