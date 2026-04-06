package arraySingleDemensional;


import java.util.Vector;

public class HyrAssignment1 {
	
	public static void main(String[] args) {
		
		//2. WAP to print the sum of the even numbers in a list
		
		Vector<Integer> num = new Vector<>();
		num.add(4);
		num.add(5);
		num.add(0);
		num.add(9);
		num.add(8);
		num.add(10);
		
		int sum =0;
		
		for (int i = 0; i < num.size(); i++) {
			if(num.get(i)%2==0) {
				sum += num.get(i);
			}
			
		}
		System.out.println(sum);
		
	}
	
	

}
