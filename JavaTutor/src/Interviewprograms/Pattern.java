package Interviewprograms;

public class Pattern {

	public static void main(String[] args) {
		int row = 4;
		
		for (int i = 0; i < row; i++) {
			for (int j = 0; j <=i; j++) {
				if((i+j)%2==0) {
					System.out.print("1 ");
				}
				else {
					System.out.print("0 ");
				}
				
			}
			System.out.println();
		}
		
	}

}
