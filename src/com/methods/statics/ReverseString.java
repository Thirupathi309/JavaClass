package com.methods.statics;

public class ReverseString {
	    // Method to reverse a string and print it
	    public static void reverseString(String s) {
	        for (int i = s.length() - 1; i >= 0; i--) {
	            System.out.print(s.charAt(i));
	        }
	        System.out.println(); // Move to the next line after printing
	    }

	    public static void main(String[] args) {
	        String s ="Rishi";
	        reverseString(s); // Calling the method
	    }

	}



