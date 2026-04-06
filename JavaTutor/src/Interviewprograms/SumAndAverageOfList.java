package Interviewprograms;

import java.util.ArrayList;
import java.util.Arrays;

public class SumAndAverageOfList {

	public static void main(String[] args) {
		/*1. WAP to print the sum & average of the elements present in list
        input: {4, 5, 0, 9, 8, 10}
		output: sum - 36 & average - 6*/
		
		ArrayList<Integer> list = new ArrayList<>(Arrays.asList(4,5,0,9,8,10));
		int sum= 0;
		for (int i = 0; i < list.size(); i++) {
			sum += list.get(i);
			}
		System.out.println(sum);
		System.out.println(sum/list.size());
		
	}

}
