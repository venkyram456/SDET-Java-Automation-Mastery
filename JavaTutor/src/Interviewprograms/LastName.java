package Interviewprograms;

public class LastName {

	public static void main(String[] args) {
		/*input 1 (First Name): Steve
		output: Jobs,S
        13. Given the first name and last name, print the last name first then followed by ","
		and first character of the first name
		input 1 (First Name): Steve   input 2 (Last Name): Jobs*/
		
		String firstName = "Steve";
		String input[] = firstName.split("");
		String lastName = "Jobs";
		
		System.out.println(lastName+","+input[0]);
	}

}
