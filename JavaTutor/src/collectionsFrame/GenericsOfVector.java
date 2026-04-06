package collectionsFrame;

import java.util.Arrays;
import java.util.Vector;

public class GenericsOfVector {

	public static void main(String[] args) {
		Object[] arr = new Object[]{1,2,3,4,5};
		Vector<String> v1 = new Vector<>();
		v1.add("venky");
		
		v1.indexOf("venky");
		
		int sum = 0;
		for(int i=0;i<v1.size();i++) {
			//sum += (Integer)   v1.get(i);
		}
		System.out.println(sum);

	}

}
