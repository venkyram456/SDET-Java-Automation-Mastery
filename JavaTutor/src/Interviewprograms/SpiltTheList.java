package Interviewprograms;

import java.util.*;

public class SpiltTheList {

	public static void main(String[] args) {
		/*3. WAP to split a list into two lists
        input: {4, 9, 8, 5, 0,10}
        output: list1 - {4, 9, 8} & list2 - {5, 0,10}*/
		
		LinkedList<Integer> list = new LinkedList<>(Arrays.asList(4,9,8,5,0,10));
		
		List<Integer> list1 = list.subList(0, 3);
		List<Integer> list2 = list.subList(3, 6);
		
		System.out.println(list1);
		System.out.println(list2);
	}

}
