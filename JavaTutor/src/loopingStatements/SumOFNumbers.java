package loopingStatements;

public class SumOFNumbers {

	public static void main(String[] args) {
		
		int A1 = 1;//sn = An/2*(A1+An)
		int An = 99;
		int result = 0;
		
		for(int i = A1;A1<=An;A1++) {
			 result += A1;
			
		}
		System.out.println("Sum of natural numbers from 1 to 99 = "+result);		
	}

}
