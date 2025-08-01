package com.javaNon_Static;
import java.util.Arrays;
public class Test {
	 public void printFullName(String firstName, String lastName) {
	        String fullName = firstName + " " + lastName;
	        System.out.println(fullName);
	    }

	    void printArray(int[] arr) {
	        System.out.println(Arrays.toString(arr));
	    }
public static void main(String[] args) {
    // Object creation
    Test t = new Test();

    int[] arr = {1, 2, 3};
    t.printArray(arr);

    t.printFullName("Srini", "IT");
}
}



