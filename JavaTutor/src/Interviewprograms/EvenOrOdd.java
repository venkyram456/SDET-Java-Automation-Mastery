package Interviewprograms;

import java.util.Arrays;
import java.util.List;

public class EvenOrOdd {

	public static void main(String[] args) {
		//int num[] = {2,5,2,67,34,10,45,39};
		List<Integer> list = Arrays.asList(2,5,2,67,34,10,45,39);
		  
		for (int i = 0; i < list.size(); i++) {
			if(list.get(i)%2==0) {
				System.out.println(list.get(i)+" is even number ");
			}
			else {
				System.out.println(list.get(i)+" is odd number ");
			}
			
		}

	}

}
