package strings;

import java.util.Arrays;

public class StringSplitMethod {

	public static void main(String[] args) {
		// This method is used to seperate anything based on the input
		
		String word = "coffe chai milk water coke,";
		System.out.println(word.split("coffe chai milk water"));
		
		//it wont print anything ,so we need to Arrays.toString method to print
		System.out.println(Arrays.toString(word.split(" ")));
		//Arrays.tostring method is used to get string in arrya string

	}

}
