package decisionMakingStatements;

import java.util.Scanner;

public class Assignment6 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the day");
		String day = sc.nextLine();
		
		switch(day.toLowerCase()) {
		case "monday","tuesday","wednesday","thursday","friday":
			System.out.println("it is weekday");
			break;
			default:{
				System.out.println("it weekend");
			}
		}
		
	}

}
