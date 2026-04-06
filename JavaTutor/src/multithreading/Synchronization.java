package multithreading;

public class Synchronization {

	public static void main(String[] args) throws InterruptedException {
		BrickCount bc = new BrickCount();
		Runnable B1 = ()->{
			for (int i = 0; i<10000; i+=50) {
				bc.countUpdate();
			}
			};
			
			Runnable B2 = ()->{
				for (int i = 0; i<10000; i+=50) {
					bc.countUpdate();
				}
				};
				
				Runnable B3 = ()->{
					for (int i = 0; i<10000; i+=50) {
						bc.countUpdate();
					}
					};
					
					Thread t1 = new Thread(B1);
					Thread t2 = new Thread(B2);
					Thread t3 = new Thread(B3);
					
					t1.start();
					t2.start();
					t3.start();
					
					t1.join();
					t2.join();
					t3.join();
					
					
					System.out.println(bc.brickCount);
			
			
	}

}

class BrickCount{
	int brickCount = 0;
	
	public synchronized void countUpdate() {
		brickCount += 50;
	}
}
