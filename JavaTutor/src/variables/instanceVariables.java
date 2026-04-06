package variables;

public class instanceVariables {
	//we create outside of the main method or method(to access instance variables we need to create object)
	int age = 32;
	
	

	public static void main(String[] args) {
		
		instanceVariables result = new instanceVariables();
		System.out.println(result.age);

	}

}
