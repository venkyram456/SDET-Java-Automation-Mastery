package switchexpression;

import java.util.Scanner;

public class SwitchExpressionAssignment1 {

	public static void main(String[] args) {
		// program for The Seasonal Wardrobe
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the season");
		String season = sc.nextLine();
		System.out.println(getOutfit(season));
		sc.close();

	}
	

	
	public static String getOutfit(String season) {
	    return switch (season.toUpperCase()) {
	        case "WINTER" -> "Wear a heavy coat and scarf.";
	        case "SPRING" -> "A light jacket should do.";
	        case "SUMMER" -> "Shorts and a T-shirt weather!";
			case "FALL" -> "Grab a sweater.";
	        default -> "Invalid season entered.";
	    };
	
		
		
		
		
	}
	
	

}
