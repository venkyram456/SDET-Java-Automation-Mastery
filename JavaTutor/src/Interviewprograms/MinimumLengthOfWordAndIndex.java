package Interviewprograms;

import java.util.Arrays;

public class MinimumLengthOfWordAndIndex {

	public static void main(String[] args) {
		String words[] = {"cofee","water","chai","dietcoke"};
		int minLength = words[0].length();
		int minIndex = 0;
		//System.out.println(words[1]);
		
		for (int i = 1; i < words.length; i++) {
			if(words[i].length()<minLength) {
				minLength = words[i].length();
				minIndex = i;
			}
			
		}
		System.out.println("minimun word is : "+words[minIndex]+" and its index is : "+minIndex);
	}

}
