package stringMethodsAssignment;

import java.util.Scanner;

public class Assignment12 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your Product Code");
		String input = sc.nextLine();
		
//		String input1[] = input.split("");
//		
//		
//		int letters = 0;
//		int numbers = 0;
//		
//		for(int i=0;i<input1.length;i++) {
//			if(input1[i].matches("[A-Z]+")) {
//				letters++;
//			}
//			else if(input1[i].matches("[0-9]+")) {
//				numbers++;
//			}
//			}
//	
//		System.out.println(letters);
//		System.out.println(numbers);
//		
//		
//		if(letters==2 && numbers==4) {
//			System.out.println("Product Code is valid");
//		}
//		else {
//			System.out.println("Product Code is invalid");
//		}
		
		if(input.matches("[A-Z]{2}[0-9]{4}")) {
			System.out.println("Product Code is valid");
		}
		else {
			System.out.println("Product Code is invalid");
		}
	}

}
