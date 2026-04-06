package Interviewprograms;

import java.util.Scanner;

public class Findingvowels {

	public static void main(String[] args) {
		// to find number of vowels present in the string
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the input");
		String input = sc.nextLine();
		String input1[] = input.split("");
		
		String vowels = "";
		
		for (int i = 0; i < input.length(); i++) {
			if(input1[i].matches("[aeiou]+")) {
				vowels += input1[i];
			}
			
		}
		System.out.println(vowels);
		
		// to check vowels are there not not
		
//		String input = "Hello";
//		boolean vowels = true;
//		if(input.matches(".*[aeiou].*")) {
//			System.out.println("true");
//		}
//		String in = "hello";
//		System.out.println(in.matches(".*[aeiou].*"));

	}

}
