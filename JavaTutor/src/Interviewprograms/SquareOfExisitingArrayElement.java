package Interviewprograms;

public class SquareOfExisitingArrayElement {

	public static void main(String[] args) {
		int num[][] = {
				{2,3,5},
				{0,1,3},
				{1,2,4}
		};
		
		for (int i = 0; i < num.length; i++) {
			for (int j = 0; j < num[i].length; j++) {
				System.out.print(num[i][j]*num[i][j]+ " ");
			}
			System.out.println(" ");
			
		}

	}

}
