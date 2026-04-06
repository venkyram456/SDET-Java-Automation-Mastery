package Interviewprograms;

public class MaximumLengthOfString {

	public static void main(String[] args) {
		/*11. Write a java program to find the max length-word in a given string (if two words
				are of same length then return the first occurring word of max-length)
		input: hello how are you Moooommmmm    output: Moooommmmm
		input: hello how are you reddy         output: hello*/
		
		String word = "hellotttt how are you reddytt";
		String input[] = word.split(" ");
		String max = input[0];
		
		for (int i = 1; i < input.length; i++) {
			if(input[i].length()>max.length()) {
				max = input[i];
				
			}
			
			}
		
		System.out.println(max);
	}

}
