package Interviewprograms;

import java.util.Iterator;

public class OddNumbersFrom200To25 {

	public static void main(String[] args) {
		// odd number from 200 to 25 in reverse order
//		int num = 200;
//		while(num>=25) {
//			if(num%2!=0) {
//				System.out.print(num+" ");
//			}
//			num--;
//		}
		
		//using for loop
		for (int i = 200; i>=25; i--) {
			if(i%2!=0) {
				System.out.println(i);
			}
			
		}
		
	}

}
