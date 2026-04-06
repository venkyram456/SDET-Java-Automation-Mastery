package Interviewprograms;

public class ToCountNumberOFCharacters {

	public static void main(String[] args) {
		String word = "java is super";
		String input[] = word.split("");
		int count = 0;
		for (int i = 0; i < input.length; i++) {
			count++;
		}
		
		System.out.println(count);

	}

}

/*output
number of characters in string "java is supers " is 13*/
