package Interviewprograms;

public class PrintNumbersDivisibleBy7From150To200 {

	public static void main(String[] args) {
//		int num = 154;
//		while(num<=200) {
//			if(num%7==0) {
//				System.out.println(num);
//			}
//			num++;
//		}
		
		// using for loop
		for (int i = 150; i <=200; i++) {
			if(i%7==0) {
				System.out.println(i+" ");
			}
			
		}

	}

}
