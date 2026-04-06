package typecasting;

public class TypeConversion {

	public static void main(String[] args) {
		byte b = 10;
		short s = 500;
		int i = 128;
		float f = 25.1f;
		long l = 7895463;
		double d = 52.55;
		
		char ch = 'A';
		
		//putting small container number in to big big container
		
		//i = b;
		
		//putting big container number in to small container
		
		//b = (byte) i;
		
		//disadvantages of typcating,when to store big number  data in to small containers if range is exceeded it will give differene number or negative number
		//b = (byte) i;
	    //System.out.println(b);
	    
	    //Automatic type promation,when we add two numbers it will automatically promot to next big data type
	    i = b+b;
	    //System.out.println(i);
	    
	    double myDouble = 9.78;
	    int myInt = (int) myDouble;
	    
	    System.out.println(myInt);
	    
	    //System.out.println('A'+5+345);
	}

}
