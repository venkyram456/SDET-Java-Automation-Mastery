package collectionsFrame;

import java.util.Collections;
import java.util.List;
import java.util.Vector;

public class AssignmentVector2 {

	public static void main(String[] args) {
		// The "Selective Number Filter" (Vector)
		
		Vector<Integer> num = new Vector<>();
		num.add(10);
		num.add(20);
		num.add(30);
		num.add(40);
		num.add(50);
		num.add(60);
		
		for (int i = 0; i <num.size(); i++) {
			
			if(num.get(i)>40) {
				System.out.println(num.get(i));
			}
			
		}
		
		List<Integer> sub = num.subList(1, 4);
		System.out.println(sub);
		
		Collections.fill(num, 0);
		
		System.out.println(num);
		

	}

}
