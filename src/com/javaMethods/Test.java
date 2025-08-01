package com.javaMethods;

public class Test {

    // Method to convert a string to uppercase
    public static String convertUppercase(String s) {
        return s.toUpperCase();
    }

    public static void main(String[] args) {
        String s = "java"; // Define the string
        System.out.println(convertUppercase(s)); // Call the method and print the result
    }
}
