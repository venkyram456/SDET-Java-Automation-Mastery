package stringMethodsAssignment;

import java.util.Scanner;

public class Assignment8 {

	public static void main(String[] args) {
		// program for palindrome
		
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the String");
		String input = sc.nextLine();
		
		StringBuilder sb = new StringBuilder(input);
		
		String reverse = sb.reverse().toString();
		
		if(reverse.equalsIgnoreCase(input)) {
			System.out.println("Yes, it is a Palindrome");
		}
		else {
			System.out.println("No, it is not a Palindrome");
		}

	}

}
