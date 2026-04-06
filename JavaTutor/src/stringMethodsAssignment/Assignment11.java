package stringMethodsAssignment;

import java.util.Scanner;

public class Assignment11 {
	
	//Write a Java program to find the count of uppercase letters, lowercase letters, digits, and special characters in a given string

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the String");
		String input = sc.nextLine();
		
		String count[] = input.split("");
		
		int upperCount = 0;
		int lowerCount = 0;
		int numbers = 0;
		int specialCharacters = 0;
		
		for(int i =0;i<count.length;i++) {
			if(count[i].matches("[A-Z]+")) {
				upperCount++;
			}
			else if(count[i].matches("[a-z]+")) {
				lowerCount++;
			}
			else if(count[i].matches("\\d+")) {
				numbers++;
			}
			else {
				specialCharacters++;
			}
		}
		System.out.println("Uppercase letters = "+upperCount);
		System.out.println("Lowercase letters = "+lowerCount);
		System.out.println("Number of digits = "+numbers);
		System.out.println("Special Characters = "+specialCharacters);
		
		
		
	}

}
