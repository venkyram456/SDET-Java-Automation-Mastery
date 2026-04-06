package finalkeyword;

//parent class
public class FinalFOrOVerriding {

	public static void main(String[] args) {


	}

	public static final void testing() {
		System.out.println("we cant overload the method if it final");
	}

}

class ChildClass extends FinalFOrOVerriding{
	
	//see here we cant override the method 
//	public static final void testing() {
//		System.out.println("we cant overload the method if it final");
//	}
	
}
