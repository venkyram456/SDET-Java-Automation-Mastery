package stringMethodsAssignment;

import java.util.Scanner;

public class Assignment15 {

	public static void main(String[] args) {

		//java program to find first repeated and non repeated characters in the give string

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the String");
		String input = "java is easy"; // java is easy

		char nonRepeated = ' ';
		char repeated = ' ';


		for(int i=0;i<input.length();i++) {
			char c = input.charAt(i);
			if(c != ' ' && input.indexOf(c)==input.lastIndexOf(c)) {
				
				nonRepeated = c;
				break;
			}
		}
		
		for(int i=0;i<input.length();i++) {
			char c = input.charAt(i);
			if(c != ' ' && input.indexOf(c)!=input.lastIndexOf(c)) {
				repeated = c;
				
				break;
			}
		}
		
		
		System.out.println("First non repeated character - " + nonRepeated);
        System.out.println("First repeated character - " + repeated);


	}

}
