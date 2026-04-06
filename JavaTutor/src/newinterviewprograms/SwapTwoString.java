package newinterviewprograms;

public class SwapTwoString {

	public static void main(String[] args) {
		String a = "Hello";
		String b = "World";
		
//		String temp = a;
//		a = b;
//		b = temp;
//		System.out.println(a);
//		System.out.println(b);
		
		//without using third variable
		a = a+b;
		b = a.substring(0,a.length()-b.length());
		a = a.substring(b.length());
		System.out.println(a);
		System.out.println(b);
		

	}

}
