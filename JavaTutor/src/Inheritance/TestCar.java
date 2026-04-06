package Inheritance;

public class TestCar extends TataNexon{
	
	

	public static void main(String[] args) {
		
		SwiftCar firstCar = new SwiftCar();
		firstCar.drive();
		
		TataSumo secondCar = new TataSumo();
		secondCar.musicSystem();
		secondCar.frontAndBackCamera();
		
		TataNexon thirdCar = new TataNexon();
		thirdCar.electricCharge();
		thirdCar.selfDrive();
		thirdCar.drive();
		
//---------------------------------- or ----------------------------------------------------------------------------
		//we create object of all classes or we can extend the last child class in multilevel inheritance and create object of own class and acess all methods
		
		
		TestCar demo = new TestCar();
		demo.drive();
		demo.musicSystem();
		demo.frontAndBackCamera();
		demo.electricCharge();
		demo.selfDrive();
		
		

	}

}
