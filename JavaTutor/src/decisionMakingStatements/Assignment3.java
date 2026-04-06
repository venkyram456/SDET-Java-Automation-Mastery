package decisionMakingStatements;

import java.util.Scanner;

public class Assignment3 {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the day name");
		String day = sc.nextLine();
		
		if(day.equalsIgnoreCase("monday")||day.equalsIgnoreCase("tuesday")||day.equalsIgnoreCase("wednesday")||day.equalsIgnoreCase("thursday")||day.equalsIgnoreCase("friday")) {
		System.out.println("Uff,its a weekday");	
		}
		else{
			System.out.println("Yayy,its a weekend");
		}
		sc.close();
	}
	

}
