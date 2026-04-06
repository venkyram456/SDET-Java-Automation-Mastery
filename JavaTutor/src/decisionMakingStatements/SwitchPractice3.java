package decisionMakingStatements;

import java.util.*;

public class SwitchPractice3 {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter the grade");
		char grade = scanner.next().toUpperCase().charAt(0);
		switch(grade) {
		case 'A':
			System.out.println("Excellent! Keep it up.");
			break;
		case 'B':
			System.out.println("Good job! You can do better.");
			break;
			case 'C':
				System.out.println("Average performance.Work hard.");
				break;
			case 'D':
				System.out.println("Just passed.Nedd more focus.");
				break;
			case 'f':
				System.out.println("Failed. Don't give up,try again!");
				break;
				default:
					System.out.println("Invalid Grade!");
			
		}
		scanner.close();
	}

}
