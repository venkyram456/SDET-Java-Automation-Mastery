package Interviewprograms;

public class ReverseNumbers {

	public static void main(String[] args) {
		int num = 45673;
		int reverse = 0;
		
		while(num!=0) {
			int remainder = num%10;
			reverse = reverse*10+remainder;
			num = num/10;
		}
		
		System.out.println(reverse);
		

	}

}
