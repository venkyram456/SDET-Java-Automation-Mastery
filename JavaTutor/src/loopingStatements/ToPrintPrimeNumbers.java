package loopingStatements;

public class ToPrintPrimeNumbers {

	public static void main(String[] args) {

		for(int i = 1; i<=10; i++)
		{
			boolean isPrime = true;
			for(int j = 2; j<=Math.sqrt(i); j++)
			{
				if(i%j==0) {
					isPrime = false;
					break;
				}
			}
			if(isPrime) {
				System.out.print(i + " ");

			}
		}
	}

}//51 3 52 4 53 5 54  6 55 7
