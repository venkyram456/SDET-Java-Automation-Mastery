package collectionsFrame;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class HyrAssignment5 {

	public static void main(String[] args) {
		
		Integer[] num = {4, 1, 9, 4, 8, 0, 5, 8, 1, 8, 6,8,8};
		ArrayList<Integer> list = new ArrayList<>(Arrays.asList(num));
		int highestCount = 0;
		int mostRepeatedElement = 0;
		while(!list.isEmpty()) {
			int count = 0;
			int target = list.get(0);
			
			String com = String.valueOf(target);
			
			for (int i = list.size()-1; i>=0; i--) {
				if(target==list.get(i)) {
					count++;
					list.remove(i);
				}
				
				
			}
			
			if(count>highestCount) {
				highestCount = count;
				mostRepeatedElement = target;
				System.out.println("the number which repeated more times is : "+mostRepeatedElement);	
				
			}
			
		}
	
			
			
				
		
			
		
	}

}
