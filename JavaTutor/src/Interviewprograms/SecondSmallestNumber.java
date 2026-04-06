package Interviewprograms;

public class SecondSmallestNumber {

	public static void main(String[] args) {
		//int num[] = {7,3,3,5,9,1,3};
		int num[] = {2,8,10,7};
		int small = Integer.MAX_VALUE;
		int secondSmall = Integer.MAX_VALUE;
		for (int i = 0; i < num.length; i++) {
			if(num[i]<small) {
				secondSmall = small;
				small = num[i];
			}
			else if(num[i]<secondSmall &&num[i] != small) {
				secondSmall = num[i];
		}
		
		
		}
		System.out.println(small);
		System.out.println(secondSmall);
	}

}
