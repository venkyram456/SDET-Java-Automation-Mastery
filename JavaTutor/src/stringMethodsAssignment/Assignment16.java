package stringMethodsAssignment;

import java.util.Scanner;

public class Assignment16 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the String");
		String input = sc.nextLine();
		String input1 = input.toUpperCase();
		//System.out.println(input1);
		
		char repeated = ' ';
		
		for(int i=0;i<input1.length();i++) {
			char c = input1.charAt(i);
			if(input1.indexOf(c)!=input1.lastIndexOf(c)) {
				repeated = c;
			}
		}
		System.out.println("Repeated letter is "+repeated);
	}
	

}
