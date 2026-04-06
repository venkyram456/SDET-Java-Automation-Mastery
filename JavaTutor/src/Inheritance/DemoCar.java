package Inheritance;

public class DemoCar {

	public static void main(String[] args) {
		
		Vehicle vc = new Vehicle();
		vc.fuelType();
		
		PetrolCar pt = new PetrolCar();
		pt.fuelType();
		
		ElectricCar et = new ElectricCar();
		et.fuelType();

	}

}
