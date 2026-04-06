package Interviewprograms;

public class ReverseString {

	public static void main(String[] args) {
		String input = "Automation";
		String input1[] = input.split("");
		
		for (int i = input1.length-1; i>=0; i--) {
			System.out.print(input1[i]);
			
		}

	}

}
