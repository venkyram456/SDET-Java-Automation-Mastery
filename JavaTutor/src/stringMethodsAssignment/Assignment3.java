package stringMethodsAssignment;

import java.util.*;

public class Assignment3 {
	
	//program to reverse a string

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the string to be reversed");
		String rev = sc.nextLine();
		char output[] = rev.toCharArray();
		
		System.out.println(output.length);
		
		for(int i = output.length-1;i>=0;i--) {
			System.out.print(output[i]);
		}
		
	}

}
