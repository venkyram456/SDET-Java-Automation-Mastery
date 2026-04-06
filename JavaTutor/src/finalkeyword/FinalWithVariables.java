package finalkeyword;

public class FinalWithVariables {
     final String name = "venky";
     final static String PI = null;
     final static int a = 20;/*final static instance variables cant be assign value even if it is not assigned in final static instance 
                             because if use static it allocate memory automatically so we have assigning  value is mandatory*/ 
     
     public FinalWithVariables() {
    	// name = "venky";//we can assign value to name only if the final instance variable is not assigned and we can assign only though constructor
    	// PI = "venky"; even for null value in final string we can change in constructor als
     }
     
	public static void main(String[] args) {
		final int i = 10;
		
		//i = 20; once we declare we cant assign it again
		parameter(10);
	}
	
	public void test() {
		//name = "gang";
	}
	
	public static void parameter(final int i) {
		System.out.println(i);//if we make parameter as final we it cant be changeg inside the method again
	}

}
