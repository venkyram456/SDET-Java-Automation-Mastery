package Interviewprograms;

import java.util.*;

public class CreateArrayFromList {

	public static void main(String[] args) {
		ArrayList<Integer> list = new ArrayList<>(Arrays.asList(4,9,8,5,0,10));
		
		int ar[] = new int[6];
		ar[0] = list.get(0);
		ar[1] = list.get(1);
		ar[2] = list.get(2);
		ar[3] = list.get(3);
		ar[4] = list.get(4);
		ar[5] = list.get(5);
		
		for (int i = 0; i < ar.length; i++) {
			System.out.println(ar[i]);
			
		}
		
		
	}

}
