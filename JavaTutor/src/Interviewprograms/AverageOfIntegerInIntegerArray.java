package Interviewprograms;

public class AverageOfIntegerInIntegerArray {

	public static void main(String[] args) {
		int num[] = {2,5,3,9,6};
		int sum = 0;
		for (int i = 0; i < num.length; i++) {
			sum += num[i];
		}
		System.out.println(sum/num.length);

	}

}
