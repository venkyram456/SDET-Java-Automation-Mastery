package Interviewprograms;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;


public class ReverseTheList {

	public static void main(String[] args) {
		
		ArrayList<Integer> list = new ArrayList<>(Arrays.asList(1,8,0,5,1,6));
		
		for (int i = list.size()-1; i>=0; i--) {
			System.out.print(list.get(i)+" ");
			
		}
		
		//program to sort the list in ascending and descending order
		
		List<Integer> list1 =  Arrays.asList(4,1,9,4,8,0,5,8,1,8,6);
		
		Comparator<Integer> com =(x,y)->y-x;
		
		Collections.sort(list1,com);
		
		System.out.println(list1);
			
			
		
	}

}
