package Interviewprograms;

import java.util.ArrayList;
import java.util.Arrays;

public class DeleteElementsFromList {

	public static void main(String[] args) {
		
		ArrayList<Integer> list = new ArrayList<>(Arrays.asList(4,9,8));
		ArrayList<Integer> list2 = new ArrayList<>(Arrays.asList(4,1,9,4,8,0,5,1,8,6));
		
		//ArrayList<Integer> list = new ArrayList<>(Arrays.asList(1,8,0,5,1,6));
		
		//System.out.println(list.indexOf(0));
		
		
		
		
		
		
		
		
		list2.removeAll(list);
		
		
		System.out.println(list2);

	}

}
