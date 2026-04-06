package stringMethodsAssignment;

import java.util.Scanner;

public class Assignment9 {

	public static void main(String[] args) {
		// Reverse the Whole Sentence (Word by Word)
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the string");
		String input = sc.nextLine();
		String input1[] = input.split(" ");
		
		for(int i=input1.length-1;i>=0;i--) {
			char rev[] = input1[i].toCharArray();
			System.out.print(rev);
			if(i<=input1.length-1)
			System.out.print(" ");	
			
		}
		

	}

}
