package Interviewprograms;

public class ReverseAString {

	public static void main(String[] args) {
		// we will reverse the string and output is repus si avaj
		
		String word = "java is super";
		String rev[] = word.split("");
		for (int i = rev.length-1; i>=0 ; i--) {
			System.out.print(rev[i]);
		}

	}

}
