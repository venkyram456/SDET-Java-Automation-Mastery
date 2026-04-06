package arraySingleDemensional;

import java.util.Arrays;
import java.util.Collections;
import java.util.Vector;

public class HyrAssignment3 {

	public static void main(String[] args) {
		// 5. WAP to print the repeated elements along with its repetition count

		String[] data = {"baby", "ball", "soap", "baby", "shampoo", "chalk", "soap", "makeup", "baby", "lotion"};
		Vector<String> list = new Vector<>(Arrays.asList(data));
		
		Collections.sort(list);
		//[baby, baby, baby, ball, chalk, lotion, makeup, shampoo, soap, soap]
		
		for (int i = 0; i < list.size(); i++) {
			int count = 1;
			
			while((i<list.size()-1)&&list.get(i).equalsIgnoreCase(list.get(i+1))) {
				count++;
				i++;
			}
			
			if(count>1) {
				System.out.println(list.get(i)+ " appers :"+ count+"times");
			}
		}
	}

}
