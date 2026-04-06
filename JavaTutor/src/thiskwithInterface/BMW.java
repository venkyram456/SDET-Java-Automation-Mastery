package thiskwithInterface;

public class BMW implements Car {

	public static void main(String[] args) {
		BMW dog = new BMW();
		dog.testing();

	}

	@Override
	public void drive() {
		System.out.println("Auto driver");
		
	}
	
	public void breaks() {
		System.out.println("Auto breaks");
	}

}
