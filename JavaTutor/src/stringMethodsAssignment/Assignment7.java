package stringMethodsAssignment;

import java.util.Scanner;

public class Assignment7 {

	public static void main(String[] args) {
		
		//program to reverse the string
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the string");
		String input = sc.nextLine();
		String input1[] = input.split(" ");
		
		for(int i =0;i<input1.length;i++) {
			StringBuilder sb = new StringBuilder(input1[i]);
			System.out.print(sb.reverse().toString() + " ");
		}

	}

}
