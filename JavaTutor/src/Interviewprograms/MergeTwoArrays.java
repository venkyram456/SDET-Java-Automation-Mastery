package Interviewprograms;

import java.util.Arrays;

public class MergeTwoArrays {

	public static void main(String[] args) {
		String input1[] = {"chai","cofee"};
		String input2[] = {"milk","water","coke"};
		String result[] = new String[input1.length+input2.length];
		for (int i = 0; i < input1.length; i++) {
			result[i] = input1[i];
		}
		
		for (int i = 0; i < input2.length; i++) {
			result[input1.length+i] = input2[i];
		}
		System.out.println(Arrays.toString(result));
	}

}
