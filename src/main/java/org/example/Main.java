package org.example;

import static org.example.ReverseLetter.reverseLetter;

public class Main {
    public static void main(String[] args) {
        String input = "J@va the be$t!123";
        String output = reverseLetter(input);

        System.out.println("Строка до:");
        System.out.println(input);
        System.out.println("Строка после:");
        System.out.println(output);
    }
}