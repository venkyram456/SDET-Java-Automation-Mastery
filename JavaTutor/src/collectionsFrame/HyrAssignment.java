package collectionsFrame;

import java.util.ArrayList;

public class HyrAssignment {
	
	//1. WAP to print the sum & average of the elements present in list

	public static void main(String[] args) {
		ArrayList<Integer> num = new ArrayList<>();
		num.add(4);
		num.add(5);
		num.add(0);
		num.add(9);
		num.add(8);
		num.add(10);
		
		int sum =0;
		
		for (int i = 0; i <num.size(); i++) {
			sum += num.get(i);
		}
		System.out.println(sum);
	}

}
