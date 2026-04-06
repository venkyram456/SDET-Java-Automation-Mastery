package Inheritance;

public class TataNexon extends TataSumo {
	
	
	
	public void selfDrive() {
		System.out.println("Car drives automatically");
	
		
	}
	
	public void electricCharge() {
		System.out.println("Car with electric charge option");
	}
	
	public void frontAndBackCamera() {
		super.frontAndBackCamera();
		//System.out.println("Remote control in mobile");
	}
	
	

}
