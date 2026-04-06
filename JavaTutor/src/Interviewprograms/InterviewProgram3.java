package Interviewprograms;

import java.util.Scanner;

public class InterviewProgram3 {
	public static void main(String[] args) {
		//program to check leap year
				Scanner sc = new Scanner(System.in);
				System.out.println("Enter month");
				String month = sc.nextLine();
				System.out.println("Enter year");
				int leap = sc.nextInt();
				System.out.println(getDays(month,leap));
				

			}
			
			public static int getDays(String month, int year) {
				return switch(month) {
				case "jan","Mar","May","July","Aug","Oct","Dec"-> 31;
				case "April","June","Sept","Nov"-> 30;
				case "FEBRUARY"->{
					if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) {
				        yield 29;
				    } else {
				        yield 28;
				    }
				}
				default -> throw new IllegalArgumentException("Unexpected value: " + month);
				
				};
	}

}
