package collectionsFrame;

import java.util.ArrayList;
import java.util.Collections;

public class AssignmentArrayList2 {

	public static void main(String[] args) {
		// The "Search & Sort" Challenge (ArrayList
		
		ArrayList<String> country = new ArrayList<>();
		country.add("India");
		country.add("Brazil");
		country.add("Japan");
		country.add("Canada");
		country.add("Newzeeland");
		country.add("SouthAfrica");
		
		Collections.sort(country);
		System.out.println(country);
		
		Collections.reverse(country);
		System.out.println(country);
		
		System.out.println(country.indexOf("India"));
		System.out.println(country.indexOf("unitedstates"));

	}

}
