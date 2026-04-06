package Interviewprograms;

public class Interveiw1 {

	public static void main(String[] args) {
		String input = "Hello";
		
		char ch[] = input.toCharArray();
		
		String input1[] = input.split("");
		
		String output = "";
		
		for (char c : ch) {
			output += c;
			System.out.println(output);
					}
		
		//System.out.println(input.subSequence(0, 3));
		
//		for (int i = 0; i < input.length(); i++) {
//			
//			System.out.println(input.subSequence(0, i+1));
//			
//		}
		
		
		
		

	}

}
