package stringMethodsAssignment;

import java.util.Scanner;

public class Assignment23 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the full name");
		String input = sc.nextLine();
		
		int dot = input.lastIndexOf(".");
		
		String fullName = input.substring(0,dot);
		
		System.out.println(fullName);
		System.out.println(fullName.length());

	}

}
