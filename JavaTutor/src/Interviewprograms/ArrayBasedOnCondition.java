package Interviewprograms;

public class ArrayBasedOnCondition {

	public static void main(String[] args) {
		 
		/*// this is the condition
		 * Output:
		 * 101 
		 * 010
		 * 010
		 */
		
		int input1[][] = {
				
				{1,2,1},
				{9,7,2},
				{7,6,4}
				
		};
		
		int input2[][] = {
				{1,6,1},
				{0,7,3},
				{1,6,4}
				
		};
		
		for (int i = 0; i < input1.length; i++) {
			for (int j = 0; j < input1[i].length; j++) {
				if(input1[i][j]==input2[i][j]) {
					System.out.print("1");
				}
				else {
					System.out.print("0");
				}
				
			}
			System.out.println(" ");
			
		}
		
		 
        }
	}


