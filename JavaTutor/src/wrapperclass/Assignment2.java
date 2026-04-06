package wrapperclass;

public class Assignment2 {

	public static void main(String[] args) {
		Integer a = Integer.valueOf(100);
		Integer b = Integer.valueOf(100);
		Integer c = Integer.valueOf(200);
		Integer d = Integer.valueOf(200);
		
		System.out.println(a==b);
		System.out.println(c==d);
		System.out.println(c.equals(d));
	}

}
