package Interviewprograms;

import java.util.ArrayList;
import java.util.Arrays;

public class DuplicatedElementsinList {

	public static void main(String[] args) {
		ArrayList<Integer> list = new ArrayList<>(Arrays.asList(4,1,9,4,8,0,5,8,1,8,6));
		int highest = Integer.MIN_VALUE;
		while(!list.isEmpty()) {
			int target = list.get(0);
			int count = 0;
			
			for (int i = 0; i <list.size(); i++) {
				if(target==list.get(i)) {
					count++;
					list.remove(i);
					i--;
					
				}
				
			}
			if(count>1) {
//				if(target>highest) {
					highest = target;
					System.out.println("Repeated "+highest);
				//}
			}
		}
		
	}

}
