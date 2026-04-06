package Interviewprograms;

import java.util.*;
import java.util.Arrays;

public class DeleteTheDuplicates {

	public static void main(String[] args) {
		ArrayList<Integer> list1 = new ArrayList<>(Arrays.asList(4,1,9,4,8,0,5,8,1,8,6));
		ArrayList<Integer> list2 = new ArrayList<>();
		
		
		
		
		for (int i = 0; i <list1.size(); i++) {//size==2
			int count = 0;
			for (int k = 0; k <list1.size(); k++) {
				if(list1.get(i)==list1.get(k)) {
					count++;
				}
				}
			
			if(count==1) {
				
				list2.add(list1.get(i));
			
			}
		}
		System.out.println(list2);
		
		
		
	}

}
