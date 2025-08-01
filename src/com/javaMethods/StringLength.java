package com.javaMethods;

public class StringLength {
	    // Method to find the length of a given string
	    public static int findLength(String s) {
	        return s.length(); // Correct method to get string length
	    }
	    public static void main(String[] args) {
	        String s = "Java"; // Example string

	        // Calling the method to find the length of the string
	        int length = findLength(s);

	        // Printing the result
	        System.out.println("Length of the string: " + length);
	    }

	}

