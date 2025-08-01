package com.javaMethods;

import java.util.Arrays; // Required for printing arrays properly

public class SampleArray {
    public static int[] add(int a, int b) {
        return new int[]{a, b, a + b}; // Return an array with inputs and their sum
    }

    public static void main(String[] args) {
        int[] result = add(10, 20); // Store the result in an array
        System.out.println(Arrays.toString(result)); // Print array in a readable format
    }
}

