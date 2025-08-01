package com.javaMethods;

public class MaxmumArray {

	    // Simple method to find the maximum element
	    public static int findMaxElement(int[] arr) {
	        int maxElement = arr[0]; // Assume first element is max
	        for (int i=0;i<arr.length;i++) { // Loop through array elements
	            if (arr[i] > maxElement) {
	                maxElement = arr[i];
	            }
	        }
	        return maxElement;
	    }
	
public static void main(String[] args) {
    int[] arr = {15, 8, 9, 2, 11, 4}; // Sample array

    // Calling the method to find the maximum element
    int max = findMaxElement(arr);

    // Printing the result
    System.out.println("Maximum element in the array: " + max);
}
}
