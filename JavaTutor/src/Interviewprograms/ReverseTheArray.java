package Interviewprograms;

public class ReverseTheArray {

	public static void main(String[] args) {
		String reverse[] = {"true","false","false","true","false","true"};
		System.out.println(reverse.length);
		
		for (int i = reverse.length-1; i>=0; i--) {
			System.out.println(reverse[i]);
		}

	}

}
