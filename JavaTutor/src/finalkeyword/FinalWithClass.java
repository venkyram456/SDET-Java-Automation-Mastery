package finalkeyword;

public final class FinalWithClass {

	public static void main(String[] args) {
		
	}

}

//if we make class as final ,another child classes cant extend that class
//class ChildClass extends FinalWithClass{
//	
//}

class FirstClass{
	public final static void main(String[] args) {
		
	}
	
}

// if we make main method as final in parent class we cant use main method in child class that extends parentclass 
//class SecondClass extends FirstClass{
//	public static void main(String[] args) {
//		
//	}
//}
