package Interviewprograms;

public class CountOfUpperLowerDigitsSpecialCharacters {

	public static void main(String[] args) {
		/*input: JavA5is&Su6p%eR
        output: Uppercase letters - 4*/
		
		String word = "JavA5is&Su6p%eR";
		String input[] = word.split("");
		int uppercase = 0;
		int lowercase = 0;
		int digits = 0;
		int special = 0;
		
		for (int i = 0; i < input.length; i++) {
			if(input[i].matches("[A-Z]+")) {
				uppercase++;
			}
			else if(input[i].matches("[a-z]+")) {
				lowercase++;
			}
			else if(input[i].matches("[\\d]+")) {
				digits++;
			}
			else {
				special++;
			}
			
		}
		System.out.println("count of upper case letters "+uppercase);
		System.out.println("count of lower case letters "+lowercase);
		System.out.println("count of digits "+digits);
		System.out.println("count of special characters "+special);

	}

}
