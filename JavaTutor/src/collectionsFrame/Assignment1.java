package collectionsFrame;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class Assignment1 {

	public static void main(String[] args) {
		Integer[] productIds = {101, 105, 102, 101, 110, 105, 105, 120, 101, 120};
		ArrayList<Integer> prod = new ArrayList<>(Arrays.asList(productIds));
		
		Collections.sort(prod);
		//[101, 101, 101, 102, 105, 105, 105, 110, 120, 120]
		
		for (int i = 0; i < prod.size(); i++) {
			int count = 1;
			while((i<prod.size()-1)&&prod.get(i).equals(prod.get(i+1))) {
				count++;
				i++;
				}
			if(count>2) {
				System.out.println(prod.get(i)+":"+count+"items in stock");
			}
			
		}

	}

}
