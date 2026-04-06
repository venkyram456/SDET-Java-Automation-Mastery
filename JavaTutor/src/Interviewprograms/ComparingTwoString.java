package Interviewprograms;

public class ComparingTwoString {

	public static void main(String[] args) {
		/*12. Compare two strings, if the characters in string 1 are present in string 2, then it
		should be printed as such in output, else '+' should be printed in output
		(ignore case difference)
		input 1: New York input 2: NWYR
        output: N+w+Y+r+*/
		
		String first = "New York";
		String second = "NWYR";
		String input[] = first.split("");
		//System.out.println(input[0]);
		
		
		for (int i = 0; i < input.length; i++) {
			if(second.contains(input[i].toUpperCase())) {
				System.out.print(input[i]);
			}
			else {
				System.out.print("+");
			}
		}
	}

}
