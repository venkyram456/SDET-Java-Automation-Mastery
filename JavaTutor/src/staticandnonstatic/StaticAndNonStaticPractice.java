package staticandnonstatic;

public class StaticAndNonStaticPractice {
	
	int age;     
	double height;
	static String name;

	public static void main(String[] args) {
		additionOFTwoNumber();

	}
	
	public static void additionOFTwoNumber() {
		int a = 20;
		int b = 30;
		int c = a+b;
		name = "batman";
		System.out.println("result"+c);
		
	}
	
	public void details() {
		age= 32;
		height = 5.5;
		name = "venky";
	}
	/*note :- instance variables and static variables both can accessed in non static methods
	but static methods can access only static varibles if we want use instance variable we have to create objects in static method*/
	
	/*not :- static methods can be called directly in main method but non static method only called by creating objects*/ 

}
