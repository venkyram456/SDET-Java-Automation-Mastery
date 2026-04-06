package Interviewprograms;

public class PrintPrimeNumbersFrom50To150UsingWhile {

	public static void main(String[] args) {
//		int num = 50;
//		while(num<=150) {
//			boolean isPrime = true;
//			int i =2;
//			while(i<Math.sqrt(num)) {
//				if(num%i==0) {
//					isPrime= false;
//					//break;
//				}
//				i++;
//			}
//				
//				if(isPrime) {
//					System.out.println(num);
//				}
//				num++;
//				
//			}
		// using for loop
		for (int i =50; i <=150; i++) {
			boolean isPrime = true;
			for (int j = 2; j <Math.sqrt(i); j++) {
				if(i%j==0) {
					isPrime = false;
					break;
				}
				
			}
			if(isPrime) {
				System.out.println(i);
			}
			
		}
		}

	}


