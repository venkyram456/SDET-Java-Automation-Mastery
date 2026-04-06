package stringMethodsAssignment;

import java.util.Arrays;
import java.util.Scanner;

public class Assignment17 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the String");
		String input = sc.nextLine();
	
		String input1[] = input.split(" ");
		
		//System.out.println(input);
		
		for(int i=0;i<input.length();i++) {
			char c = input.charAt(i);
			String r = String.valueOf(c);
			if(r.equals("a") || r.equals("e") || r.equals("i") || r.equals("o") || r.equals("u")) {
				System.out.println("First vowel in the string is  "+r);
				break;
			}
			
			
		}

	}

}
