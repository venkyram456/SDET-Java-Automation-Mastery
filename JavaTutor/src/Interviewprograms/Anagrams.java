package Interviewprograms;

import java.util.Arrays;

public class Anagrams {

	public static void main(String[] args) {
		/*Round 13: Anagram Check
		Task: Write a program to check if two Strings are Anagrams (contain the same characters in a different order).

		Requirements:

		Input: str1 = "listen", str2 = "silent" → Output: Anagram

		Input: str1 = "test", str2 = "best" → Output: Not an Anagram

		Hint: You can use Arrays.sort() on character arrays to compare them easily.*/
		
		String word = "listen";
		String word2 = "silent";
		String input1[] = word.split("");
		String input2[] = word2.split("");
		Arrays.sort(input1);
		Arrays.sort(input2);
		String str = Arrays.toString(input1);
		String str2 = Arrays.toString(input2);
		if(str.equals(str2)) {
			System.out.println("it is anagrams");
		}
		else {
			System.out.println("it is not anagrams");
		}

	}

}
