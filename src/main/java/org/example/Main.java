package org.example;

public class Main {
    public static void main(String[] args) {
        String input = "J@va the be$t!123";
        String output = reverseLetter(input);

        System.out.println("Строка до:");
        System.out.println(input);
        System.out.println("Строка после:");
        System.out.println(output);
    }

    public static String reverseLetter(String input) {
        if (input == null) {
            throw new IllegalArgumentException("Строка не должна быть null!");
        }

        if (input.isBlank()) {
            throw new IllegalArgumentException("Строка пустая!");
        }

        if (input.length() == 1) {
            throw new IllegalArgumentException("В строке один символ!");
        }

        if (!input.matches(".*\\p{L}.*")) {
            throw new IllegalArgumentException("В строке нет букв!");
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