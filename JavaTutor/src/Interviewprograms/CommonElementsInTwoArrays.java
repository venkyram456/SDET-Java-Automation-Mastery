package Interviewprograms;

import java.util.TreeSet;

public class CommonElementsInTwoArrays {

	public static void main(String[] args) {
		int input1[][] = {
				{1,2,1},
				{9,7,2},
				{7,6,4}
				
		};
		
		int input2[][] = {
				{2,6,8,6},
				{0,1,3,9,7},
				{7,2,0},
				{8,3}
				
		};
		
		TreeSet<Integer> set1 = new TreeSet<>();
		
		
		
		for (int[] row : input1) {
			for (int val : row) {
				set1.add(val);
			}
			
		}
		TreeSet<Integer> set2 = new TreeSet<>();
		for (int[] row : input2) {
			for (int val : row) {
				set2.add(val);
			}
			
		}
		
		set1.retainAll(set2);
		
		System.out.println(set1);
		
		

	}

}
