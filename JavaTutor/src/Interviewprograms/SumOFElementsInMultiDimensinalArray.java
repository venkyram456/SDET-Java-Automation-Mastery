package Interviewprograms;

public class SumOFElementsInMultiDimensinalArray {

	public static void main(String[] args) {
		int num[][] = {
				{8,1,4},
				{9,7,2},
				{7,6,4}
		};
		int sum = 0;
		for (int i = 0; i < num.length; i++) {
			for (int j = 0; j < num[i].length; j++) {
				sum += num[i][j];
				
			}
			
		}
		System.out.println(sum);

	}

}
