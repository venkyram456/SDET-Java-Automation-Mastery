package Interviewprograms;

import java.util.Arrays;

public class FindFirstRepeatedAndNonRepeated {

	public static void main(String[] args) {
		/*input: java is easy
        output: first repeated character - a, first non-repeated character - j*/
		
		String word = "java is easy";
		char input[] = word.toCharArray();
		char firstRepeated = ' ';
		char firstNonRepeated = ' ';
		for (int i = 0; i < input.length; i++) {
			if(input[i]!=' ' && word.indexOf(input[i])==word.lastIndexOf(input[i])) {
				firstNonRepeated = input[i];
				break;
			}
	}
		for (int i = 0; i < input.length; i++) {
			if(input[i]!=' ' && word.indexOf(input[i])!=word.lastIndexOf(input[i])) {
				firstRepeated = input[i];
				break;
			}
		}
		
		
		System.out.println("first non repeated "+firstNonRepeated);
		System.out.println("first repeated "+firstRepeated);

	}}
