package Interviewprograms;

import java.util.Arrays;

public class SortingNumbersWithoutUsingSortMethod {
public static void main(String[] args) {
	int[] arr = {5, 2, 8, 7, 1};

	for (int i = 0; i < arr.length; i++) {
	    for (int j = 0; j < arr.length - 1; j++) {
	        // If left element is greater than right, swap them
	        if (arr[j] > arr[j + 1]) {
	            int temp = arr[j];
	            arr[j] = arr[j + 1];
	            arr[j + 1] = temp;
	        }
	    }
	}
	// Now print the array
	System.out.println(Arrays.toString(arr));
	
}
}
