package stringMethodsAssignment;

import java.util.Arrays;
import java.util.Scanner;

public class Assignment5 {

	public static void main(String[] args) {
		
		// program to reverse each word of the string
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the string");
		String input = sc.nextLine();
		
		String output[] = input.split(" ");
		
		System.out.println(output.length);
		
		for(int i=output.length-1;i>=0;i--) {
			char ch[] = output[i].toCharArray();
			for(int j=ch.length-1;j>=0;j--) {
				System.out.print(ch[j]);
				
			}
			System.out.print(" ");
		}
		
		
		
//		for(String word : output) {
//			char reverse[] = word.toCharArray();
//			for(int i=reverse.length-1;i>=0;i--) {
//				System.out.print(reverse[i] + " ");
//			}
//			}
		
		
		
		
		

	}

}
