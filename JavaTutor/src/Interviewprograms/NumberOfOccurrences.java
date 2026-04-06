package Interviewprograms;

public class NumberOfOccurrences {

	public static void main(String[] args) {
		// how many times l is there in string and output is 3
		
		String word = "Hello world";
		String input[] = word.split("");
		int count = 0;
		for (int i = 0; i < input.length; i++) {
			if(input[i].equals("l")) {
				count++;
			}
			
		}
		System.out.println(count);

	}

}
