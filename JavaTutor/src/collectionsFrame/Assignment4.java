package collectionsFrame;

import java.util.ArrayList;
import java.util.Arrays;

public class Assignment4 {

	public static void main(String[] args) {
		
//		ArrayList<String> list = new ArrayList<>(Arrays.asList("Apple", "Banana", "Orange", "Mango", "Grapes","promogranet"));
//		
//		ArrayList<String> list1 = new ArrayList<>(Arrays.asList("Apple", "Orange", "Grapes"));
//		
//		
//		for (int i = 0; i <list1.size(); i++) {
//			for (int j = 0; j <list.size(); j++) {
//				if(list1.get(i).equals(list.get(j))) {
//					list.remove(i);
//					
//				}
//				
//			}
//			
//		}
//		
//		System.out.println(list);
		// Box 1: Expected Data
        ArrayList<String> expected = new ArrayList<>(Arrays.asList("Apple", "Banana", "Orange", "Mango", "Grapes", "Pomegranate"));
        
        // Box 2: Actual Data found in the system
        ArrayList<String> actual = new ArrayList<>(Arrays.asList("Apple", "Orange", "Grapes"));

        // Box 3: Empty Box for Matched items
        ArrayList<String> matched = new ArrayList<>();
        
        // Box 4: Empty Box for Missing items
        ArrayList<String> missing = new ArrayList<>();

        // Logic: Iterate through expected and "sort" into the result boxes
        for (String fruit : expected) {
            if (actual.contains(fruit)) {
                matched.add(fruit);
            } else {
                missing.add(fruit);
            }
        }

        System.out.println("✅ Verification Complete:");
        System.out.println("Matched Items (Box 3): " + matched);
        System.out.println("Missing Items (Box 4): " + missing);
	}

}
