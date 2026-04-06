package collectionsFrame;

import java.util.Arrays;
import java.util.Vector;

public class Assignment2 {

	public static void main(String[] args) {
		String[] list = {"apple", "apple", "apple", "banana", "cherry", "cherry", "grape", "grape", "grape", "grape"};
		Vector<String> fruits = new Vector<>(Arrays.asList(list));
		
		
		for (int i = 0; i < fruits.size(); i++) {
			int count = 1;
			while((i<fruits.size()-1)&&fruits.get(i).equalsIgnoreCase(fruits.get(i+1))) {
				count++;
				i++;
			}
			if(count>2) {
				System.out.println("Bulk fruit in stock :"+fruits.get(i));
			}
			else if(count==1) {
				System.out.println("Rare fruit in stock :"+fruits.get(i));
			}
			
			
		}
		

	}

}
