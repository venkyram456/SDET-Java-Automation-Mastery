package Interviewprograms;

public class ReverseAndUpperCaseWords {

	public static void main(String[] args) {
		String word = "This is a test String";
		
		String input[] = word.split(" ");
		for (int i = input.length-1; i>=0 ; i--) {
			System.out.print(input[i].toUpperCase()+ " ");
		}

	}

}
