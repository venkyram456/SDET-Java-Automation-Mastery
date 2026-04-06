package printingstatements;

import java.util.Date;

public class MyDetails {
	public static void main(String[] args) {
		//Types of printing statements
		System.out.print("My name is Venkatesh");
		System.out.println(" R");
		//formating printing statements(boolean)
		System.out.printf("My character is Batman : %b%n","True");
		//formating printing statements(single character)
		System.out.printf("My name intial is %c%n",'R');
		//formating printing statements(integer)
		System.out.printf("My age is %d%n",32);
		
		//formating printing statements(scientific notations)
		double distanceOFSunAndEartn = 149600000000.0;
		System.out.printf("Distance between earth and sun is  %.3e%n",distanceOFSunAndEartn);
		System.out.printf("meter of blood cell is %.1e%n",0.000007);
		System.out.printf("Ronadam scentific notation %e%n",12345.6789);
		System.out.printf("Ronadam scentific notation %E%n",12345.6789);
		System.out.printf("Ronadam scentific notation %g%n",12345.6789);
		
		//formating printing statements(String)
		System.out.printf("Name company is : %s%n","Vernit");
		
		//formating printing statements(Date and time)
		System.out.printf("Today's Date and Time is : %tc%n",new Date());
		
		//formating printing statements(new line) in above line we use %n to print next line
		
		//formating printing statements(percentage)
		System.out.printf("My percentage in Msc is : %.2f%%%n",75.55);
		
		
		
		
		
		
		
	}

}
