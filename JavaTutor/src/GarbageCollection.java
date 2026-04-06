
public class GarbageCollection {

	public static void main(String[] args) {
		GarbageCollection g1 = new GarbageCollection();
		GarbageCollection g2 = new GarbageCollection();
		GarbageCollection g3 = new GarbageCollection();
		
		g1 = null;
		g2 = g3;
		
		new GarbageCollection();
		
		
		System.gc();

	}
	
	public void finalize() {
		System.out.println("BLock");
	}

}
