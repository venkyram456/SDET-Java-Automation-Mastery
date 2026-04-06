package Interface;

public interface Mobile {
	
	public void internalMemory();
	
	public void ram();
	
	public void network();
	
	public void display();
	
	public void camera();
	
	default void screenCasting() {
		newfutureUpdates();
		System.out.println("Screen casting to TV feteure is available");
	}
	
	static void dualSim() {
		newfutureUpdates();
		System.out.println("We can have second sim option for mobiles");
	}
	
	private static void newfutureUpdates() {
		System.out.println("check for new updates here");
	}
	
	

}
