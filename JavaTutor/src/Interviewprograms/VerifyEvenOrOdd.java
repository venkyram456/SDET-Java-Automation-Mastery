package Interviewprograms;

import java.util.Scanner;

public class VerifyEvenOrOdd {

	public static void main(String[] args) {
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter the number");
			int num = sc.nextInt();
		if(num%2==0) 
			System.out.println("it is even");
		else
			System.out.println("it is odd");
		
		//using switch statement
		switch(num%2) {
		case 0:
			System.out.println("its even number");
			break;
		case 1,-1:
			System.out.println("its odd number");
			break;
		}
	}

}
