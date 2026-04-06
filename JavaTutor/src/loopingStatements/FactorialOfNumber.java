package loopingStatements;

public class FactorialOfNumber {

	public static void main(String[] args) {

		//5! = 1*2*3*4*5
		int sum = 1;
		for(int i =1;i<6;i++) {
			sum  *= i;
			}
		System.out.println("5! ="+sum);
	}

}
