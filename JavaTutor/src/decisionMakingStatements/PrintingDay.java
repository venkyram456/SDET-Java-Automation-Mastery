package decisionMakingStatements;

import java.util.*;

public class PrintingDay {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter Day name");
		String day = scanner.nextLine();
		//boolean weekend = true;
		String[] weekday =  {"monday","Tuesday","Wensday","Thurday","Firday"};
		if(day.equalsIgnoreCase("sunday") || day.equalsIgnoreCase("saturday")) {
			System.out.println("Yayy,its a weekend");
		}else if (day.equalsIgnoreCase("monday") || day.equalsIgnoreCase("Tuesaday") || day.equalsIgnoreCase("wednesday") || day.equalsIgnoreCase("Thursday")
				|| day.equalsIgnoreCase("Firday")) {
			System.out.println("Uff,its a weekday");
		}
	}

}
