package functionalinterface;

public class Bmw {

	public static void main(String[] args) {
		
		Car cc = new Car() {

			@Override
			public void drive() {
				System.out.println("Functional Interface");
				
			}
			
			
			
		};
	

	}

}
