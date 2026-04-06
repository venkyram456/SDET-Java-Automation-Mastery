package Interviewprograms;



public class InterviewProgam1 {

	public static void main(String[] args) {
		// find the missing number in the array
		
		int missingNumber[] =  {8,2,4,5,7,1,3};
		
		//System.out.println(missingNumber[0]);
		
		
		for (int i = 1; i < missingNumber.length+2; i++) {
			int count = 0;
			for (int j = 0; j < missingNumber.length; j++) {
				if(i==missingNumber[j]) {
					count++;
				}
				
			}
			if(count==0) {
				System.out.println("missing number is"+i);
			}
			
		}
		
		
		
		
		
	
		


	}

}
