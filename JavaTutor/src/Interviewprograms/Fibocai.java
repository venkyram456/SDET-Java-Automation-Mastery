package Interviewprograms;

import java.util.Scanner;

public class Fibocai {

	public static void main(String[] args) {
//		int i = 0,j=1;
//		
//		for (int k = 0; k <10; k++) {
//			System.out.print(i+" ");
//			int result = i+j;
//			i = j;
//			j = result;
//		}
Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter the number of terms: ");
        int n = sc.nextInt();
        
        int firstTerm = 0, secondTerm = 1;
        
        System.out.println("Fibonacci Series up to " + n + " terms:");

        for (int i = 1; i <= n; i++) {
            System.out.print(firstTerm + ", ");

            // Calculate the next term
            int nextTerm = firstTerm + secondTerm;
            firstTerm = secondTerm;
            secondTerm = nextTerm;
        }

	}

}

/*0 + 1 = 1

1 + 1 = 2

1 + 2 = 3

2 + 3 = */
