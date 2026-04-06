package stringMethodsAssignment;

import java.util.Scanner;

public class Assignment14 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the phone number");
		String input = sc.nextLine();
		
		if(input.matches("[0-9]{3}-[0-9]{4}")) {
			System.out.println("number is valid");
		}
		else {
			System.out.println("number is not valid");
		}
			
	}

}
