package Interviewprograms;

import java.util.Arrays;

public class CreateArrayForEvenWords {

	public static void main(String[] args) {
		/*input: java is super keka easy and awesome
		output: {"is", "keka", "and"}*/
		
		String word = "java is super keka easy and awesome welcome";
		String input[] = word.split(" ");
		String array[] = new String[input.length/2];
		
		int j =0;
		
		for (int i = 0; i < input.length; i++) {
			if(i%2!=0) {
				array[j] = input[i];
				j++;
			}
			
		}
		
		System.out.println(Arrays.toString(array));

	}

}
