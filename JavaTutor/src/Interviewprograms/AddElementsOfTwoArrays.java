package Interviewprograms;

public class AddElementsOfTwoArrays {

	public static void main(String[] args) {
//		int input1[][] = {
//				{1,2,1},
//				{9,7,2},
//				{7,6,4}
//				
//		};
//		
//		int input2[][] = {
//				{2,6,8},
//				{0,1,3},
//				{1,2,4}
//				
//		};
//		
//		for (int i = 0; i < input1.length; i++) {
//			for (int j = 0; j < input1[i].length; j++) {
//				System.out.print(input1[i][j]+input2[i][j]+ " ");
//			}
//			System.out.println(" ");
//			
//		}
		int input1[][] = {
                {1,2,1},
				{9,7,2},
				{7,6,4}
           
       };
       
       int input2[][] = {
           
                {2,6,8},
				{0,1,3},
				{1,2,4}
           
       };
       
       for(int i =0;i<input1.length;i++){
         for(int j =0;i<input1[i].length;j++)  {
             System.out.print(input1[i][j]+input2[i][j]+ " ");
         }
         System.out.println(" ");
       }

	}

}
