package Interviewprograms;

import java.util.*;

public class SumOfEvenInList {

	public static void main(String[] args) {
		/*WAP to print the sum of the even numbers in a list
        input: {4, 5, 0, 9, 8, 10}
		output: 22*/
		
		Vector<Integer> list = new Vector<>(Arrays.asList(4,5,0,9,8,10));
		int sum = 0;
		for (int i = 0; i <list.size(); i++) {
			if(list.get(i)%2==0) {
				sum += list.get(i);
			}
			
			
			
		}
		System.out.println(sum);
	}

}
