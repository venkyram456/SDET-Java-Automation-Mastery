package Interviewprograms;

public class InterchangeValuesOFArray {

	public static void main(String[] args) {
		int input1[][]= {
				{1,8,4},
				{9,7,2},
				{7,6,4}
				
		};
		
		for (int i = 0; i < input1.length; i++) {
			for (int j = 0; j < input1.length; j++) {
				System.out.print(input1[j][i]+" ");
			}
			System.out.println(" ");
			
	}
		
		
		
		
	}

}
//output is
/*1 9 7  
8 7 6  
4 2 4  */
