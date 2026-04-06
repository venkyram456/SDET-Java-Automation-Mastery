package arraySingleDemensional;

import java.util.ArrayList;

public class HyrAssignment4 {

	public static void main(String[] args) {
		// 4. WAP to merge two lists into a single list
		
		ArrayList<Integer> num = new ArrayList<>();
		num.add(4);
		num.add(9);
		num.add(8);
		
		ArrayList<Integer> num1 = new ArrayList<>();
		num1.add(5);
		num1.add(0);
		num1.add(10);
		
		num.addAll(num1);
		
		System.out.println(num);
		
		

	}

}
