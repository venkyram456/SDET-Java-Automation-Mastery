package Interviewprograms;

import java.util.Scanner;

public class ArmstrongNumber {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        System.out.println("Enter number");
        
        int original = sc.nextInt(); // Get it as an int first
        String s = String.valueOf(original); // Convert to string for length/splitting
        char[] digits = s.toCharArray(); 
        
        
        int len = digits.length;
        
        int result = 0;

        for (int i = 0; i < len; i++) {
            // Character.getNumericValue turns '1' into the number 1
            int base = Character.getNumericValue(digits[i]);
            result += Math.pow(base, len) ;//(int) Math.pow(base, len);
            
        }

        if (result == original) {
            System.out.println("It is ArmstrongNumber");
        } else {
            System.out.println("It is not ArmstrongNumber");
        }
		


	}

}

/*The LogicFor a 3-digit number like 153:
Separate the digits: 1, 5, 3
Count the digits: 3
Raise each digit to the power of 3: 1^3 + 5^3 + 3^3
Calculate: 1 + 125 + 27 = 153
Since the result ($153$) matches the original number, it is an Armstrong Number.
For a 4-digit number like 1634, you would raise each digit to the power of 4:
	1^4 + 6^4 + 3^4 + 4^4 = 1 + 1296 + 81 + 256 = 1634.*/
