package Interviewprograms;

public class NumberOfWordsInString {

	public static void main(String[] args) {
		// in this program we find number of words in string and output is 3
		String word = "java is super";
		String input[] = word.split(" ");
		int count = 0;
		for (int i = 0; i < input.length; i++) {
			count++;
			
		}
		
		System.out.println(count);
	}

}
