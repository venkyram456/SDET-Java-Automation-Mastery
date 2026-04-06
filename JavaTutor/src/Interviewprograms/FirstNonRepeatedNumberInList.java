package Interviewprograms;

import java.util.Arrays;
import java.util.List;

public class FirstNonRepeatedNumberInList {

	public static void main(String[] args) {
		List<Integer> list1 =  Arrays.asList(4,1,9,4,8,0,5,8,1,8,6);
		//System.out.println(list1.indexOf(9));
		//System.out.println(list1.lastIndexOf(9));
		int nonRepeated = 0;
		for (int i = 0; i <list1.size(); i++) {
			if(list1.indexOf(list1.get(i))==list1.lastIndexOf(list1.get(i))) {
				System.out.println(list1.get(i));
				break;
				
			}
			
		}
	}

}
