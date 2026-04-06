package thiswithabstractclass;

public class Normalclass {

	public static void main(String[] args) {
		Chiru mov = new Chiru() {

			@Override
			public void drive() {
				
				
			}
			
		};
		mov.setmovie("Stalin");
		System.out.println(mov.getmovie());
	}

}
