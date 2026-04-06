package Interviewprograms;

import java.util.*;

public class MergeTwoList {

	public static void main(String[] args) {
		/*4. WAP to merge two lists into a single list
        input1: {4, 9,8}
		input2: {5, 0,10}
		output: {4, 9, 8, 5, 0,10]*/
		
		ArrayList<Integer> list1 = new ArrayList<>(Arrays.asList(4,9,8));
		ArrayList<Integer> list2 = new ArrayList<>(Arrays.asList(5,0,10));
		
		list1.addAll(list2);
		
		System.out.println(list1);
		

		

		
	}

}
