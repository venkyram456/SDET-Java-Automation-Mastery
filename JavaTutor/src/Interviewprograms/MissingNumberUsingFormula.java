package Interviewprograms;

public class MissingNumberUsingFormula {

	public static void main(String[] args) {
		/* TO find the missing number we have to use formula n(n+1)/2 ,here n means length of the array
		and substract with sum of array*/
		int[] arr =  {1, 2, 4, 5, 6};
		int size = arr.length;
		int range = size*(size+1)/2;
		int sum =0;
		for (int i = 0; i < arr.length; i++) {
			sum += arr[i];
		}
		int missingNumber = sum-range;
		System.out.println(missingNumber);

	}

}
