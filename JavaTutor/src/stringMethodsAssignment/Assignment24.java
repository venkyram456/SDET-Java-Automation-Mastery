package stringMethodsAssignment;

import java.util.Scanner;

public class Assignment24 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the string");
		String input = sc.nextLine();
		
	  StringBuilder sb = new StringBuilder(input);
	  String palindrome = sb.reverse().toString();
	  
	  if(input.equals(palindrome)) {
		  System.out.println("it is a palindrome");
	  }
	  else {
		  System.out.println("it is not palindrome");
	  }

	}

}
