package arraySingleDemensional;

import java.util.ArrayList;
import java.util.List;

public class HyrAssignment2 {

	public static void main(String[] args) {
		// 3. WAP to split a list into two lists
		
		ArrayList<Integer> num = new ArrayList<>();
		num.add(4);
		num.add(9);
		num.add(8);
		num.add(5);
		num.add(0);
		num.add(10);
		
		List<Integer> list1 = num.subList(0, 3);
		List<Integer> list2 = num.subList(3, 6);
		
		
		System.out.println("List1 is :"+list1);
		System.out.println("List2 is :"+list2);
		

	}

}
