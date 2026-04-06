package stringMethodsAssignment;

import java.util.Arrays;
import java.util.Scanner;

public class Assignment19 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the string");
		String input = sc.nextLine();
		
		
	
		String input1[] = input.split(" ");
		
		String max = input1[0];
		
		for (int i = 1; i <input1.length; i++) {
			if(input1[i].length()>max.length()) {
				max = input1[i];
				
				
			}
			
		}
		
		
		System.out.println(max);
		

	}

}
