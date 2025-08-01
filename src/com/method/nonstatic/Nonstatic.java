package com.method.nonstatic;

public class Nonstatic {
	
	    int id;
	    String name;

	    // Method to print full name
	    public void getfullName(String fname, String lname) {
	        System.out.println("Full Name: " + fname + " " + lname);
	    }

	    public static void main(String[] args) {
	        // Creating an object of the class
	        Nonstatic person = new Nonstatic();

	        // Calling the method with example values
	        person.getfullName("John", "Doe");
	    }
	}
