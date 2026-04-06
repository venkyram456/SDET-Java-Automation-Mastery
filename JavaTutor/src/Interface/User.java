package Interface;

public class User {

	public static void main(String[] args) {
		
		Mobile s24 = new Samsung();
		s24.internalMemory();
		s24.ram();
		s24.display();
		s24.network();
		s24.camera();
		s24.screenCasting();
		
		SampleMobile xo = new Xioami();
		xo.intelProceesor();
		
		Mobile.dualSim();
		

	}

}
