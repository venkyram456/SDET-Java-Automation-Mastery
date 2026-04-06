package Interviewprograms;

public class PrintEvenNumbersFrom200To500 {

	public static void main(String[] args) {
//		int num = 200;
//		while(num<500) {
//			System.out.println(num);
//			num+=2;
//		}
		
		// using for loop
		
		for(int i =200;i<+500;i++) {
			if(i%2==0) {
				System.out.print(i+" ");
			}
		}

	}

}
