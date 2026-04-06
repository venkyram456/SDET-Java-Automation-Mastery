package stringMethodsAssignment;

import java.util.Arrays;
import java.util.Scanner;

public class Assignment1 {

	public static void main(String[] args) {
		
		//java program to count number of words in string
		
		
	
		String input = "java is super";
		System.out.println(input.split(" "));
		
		String output[] = input.split(" ");
		
		
		
		String word = Arrays.toString(output);
		
		System.out.println(output.length);
		
		
		String answer = "";
		
		for(String words : output) {
			System.out.println(words);
		}

	}

}
