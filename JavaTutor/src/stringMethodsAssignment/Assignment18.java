package stringMethodsAssignment;

import java.util.Arrays;
import java.util.Scanner;

public class Assignment18 {
	
	public static void main(String[] args) {
		
		//java program to create an array using words at even position in a string
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the String"); //java is super keka awesome and easy
		String input = sc.nextLine();
		String output[] = input.split(" ");
		//System.out.println(output);
		
		String arr2 = "is keka and";
		String arr3 = Arrays.toString(arr2.split(" "));
		
		
		String arr = "";
		
		
		
		
		for(int i=0;i<output.length;i++) {
			if(i%2!=0) {
				arr += output[i];
				
				//System.out.print(arr1 + " ");
				
			}
			
			
		}
		String arr1 = Arrays.toString(arr.split(" "));
		System.out.print(arr1 + " ");
		
		
		
	}
	

}
