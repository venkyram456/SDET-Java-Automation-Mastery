package Interviewprograms;

public class MaximumNumberWithIndex {

	public static void main(String[] args) {
		int num[] = {2,5,1,9,6};
		int max = num[0];
		int maxIndex = 0;
		
		for (int i = 1; i < num.length; i++) {
			if(num[i]>max) {
				max = num[i];
				maxIndex = i;
			}
		}
		
		System.out.println("Highest number : "+max+" and it index : "+maxIndex);
	}

}
