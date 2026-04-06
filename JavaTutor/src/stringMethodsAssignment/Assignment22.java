package stringMethodsAssignment;

import java.util.Scanner;

public class Assignment22 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the filename");
		String input = sc.nextLine();
	
		int dot = input.lastIndexOf(".");
		
		String extention = input.substring(dot+1);
		
		System.out.println(extention );
		
		sc.close();
		

	}

}
