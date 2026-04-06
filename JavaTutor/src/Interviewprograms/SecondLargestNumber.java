package Interviewprograms;

public class SecondLargestNumber {

	public static void main(String[] args) {
		int num[] = {2,3,5,9,1,3,7,8};
		int max = 0;
		int secondMax = 0;
//	    
//		
		
		
		for (int i = 1; i < num.length; i++) {
			if(num[i]>max) {
				secondMax = max;
				max = num[i];
			}
			else if(num[i] > secondMax && num[i]!=max) {
				secondMax = num[i];
			}
}
		
		System.out.println(secondMax);
		

		
		
		

	}

}
