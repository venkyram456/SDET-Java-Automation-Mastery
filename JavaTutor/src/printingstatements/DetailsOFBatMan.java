package printingstatements;

import java.util.*;

public class DetailsOFBatMan {
	public static void main(String[] args) {
		
		System.out.print("Name = Bruce");
		System.out.println(" Last name = Wayne");
		
		System.out.printf("Character is Batman %b%n","True");
		System.out.printf("Father name = %s%n","Thomas Wayne");
		System.out.printf("Age = %d%n",32);
		System.out.printf("Bruce Wayne intial = %c%n",'T');
		System.out.printf("Today's Date = %tc%n",new Date());
		System.out.printf("DOB = %s%n","April 7 1915");
		System.out.printf("Weight = %fkg%n",85.55);
		System.out.printf("Batman effort percentage = %d%%%n",100);
		double distanceBetweenSunAndEarth = 149600000000.0;
		System.out.printf("Distance from Sun and Earth is %.2e%n",distanceBetweenSunAndEarth);
		
		
	}

}
