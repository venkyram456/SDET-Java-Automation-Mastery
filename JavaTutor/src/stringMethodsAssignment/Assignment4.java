package stringMethodsAssignment;

import java.util.Scanner;

public class Assignment4 {

	public static void main(String[] args) {
		
		// program to remove spaces at starting and ending of string
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the string");
		String space = sc.nextLine();
		
		System.out.println(space.trim());

	}

}
