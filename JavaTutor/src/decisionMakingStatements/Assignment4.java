package decisionMakingStatements;

import java.util.Scanner;

public class Assignment4 {
	public static void main(String[] args) {

		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the day name");
		int num = sc.nextInt();
		
		switch(num%2) {
		case 0:
			System.out.println("it is even");
			break;
		case 1,-1:
			System.out.println("it is odd");
		break;
			
		}


	}

}
