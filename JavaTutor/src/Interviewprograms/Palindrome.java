package Interviewprograms;

import java.util.Scanner;

public class Palindrome {

	public static void main(String[] args) {
//		String pal = "roor";
//		StringBuilder sb = new StringBuilder(pal);
//		String rev = sb.reverse().toString();
//		if(rev.equals(pal)) {
//			System.out.println("it a palindrome");
//		}
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter file name");
		String fileName = sc.nextLine();
		StringBuilder sb = new StringBuilder(fileName);
		String rev = sb.reverse().toString();
		if(fileName.equals(rev)) {
			System.out.println("it is palindrome");
		}
		else {
			System.out.println("it is not palindrome");
		}
		
	}

}
