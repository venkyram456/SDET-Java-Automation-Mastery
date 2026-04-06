package Interviewprograms;

import java.util.Scanner;

public class WeekdayAndWeekend {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the day");
		String day = sc.nextLine();
		if(day.equalsIgnoreCase("monday")||day.equalsIgnoreCase("tuesday")||day.equalsIgnoreCase("wednesday")||day.equalsIgnoreCase("thursday")||day.equalsIgnoreCase("firday")){
			System.out.println("Uff,its weekday");
		}
		else if(day.equalsIgnoreCase("saturday")||day.equalsIgnoreCase("sunday")) {
			System.out.println("Yayy,its weekend");
		}
		else {
			System.out.println("invalid day");
		}

	}

}
