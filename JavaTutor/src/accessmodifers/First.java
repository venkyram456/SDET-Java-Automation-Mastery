package accessmodifers;

public class First {
	
	int i = 20;

	public static void main(String[] args) {
		int j = 30;
		//System.out.println(j+i);
		

	}
	public First() {
		System.out.println("Constructor");
	}
	
	void meth() {
		test();
		i = 45;
		
	}
	
	void test() {
		meth();
	}

}
