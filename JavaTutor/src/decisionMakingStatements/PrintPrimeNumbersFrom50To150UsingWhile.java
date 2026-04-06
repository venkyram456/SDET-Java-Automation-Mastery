package decisionMakingStatements;

public class PrintPrimeNumbersFrom50To150UsingWhile {

	public static void main(String[] args) {
		int num = 50;
		while(num<=150) {
			boolean isPrime = true;
			int i =2;
			while(i<Math.sqrt(num)) {
				if(num%i==0) {
					isPrime= false;
					//break;
				}
				i++;
			}
				
				if(isPrime) {
					System.out.println(num);
				}
				num++;
				
			}
		}

	}


