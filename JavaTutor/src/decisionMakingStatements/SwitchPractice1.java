package decisionMakingStatements;

import java.util.*;

public class SwitchPractice1 {

	public static void main(String[] args) {
//		Scanner scanner = new Scanner(System.in);
//		System.out.println("Please enter the number");
//		int number = scanner.nextInt();
		int number = 10;
		switch(number%2) {
		case 0:
			System.out.println("number is even");
			break;
		case 1,-1:
			System.out.println("number is odd");
		break;
		}
	}

}
