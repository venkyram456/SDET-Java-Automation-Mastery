package multithreading;

public class Thread4 {

	public static void main(String[] args) throws InterruptedException {
		Runnable r1 = ()->{
			for (int i = 0; i<10; i++) {
				System.out.println("Task3"+"\n"+Thread.activeCount()+"\n"+Thread.currentThread().getName()+"\n"+Thread.currentThread().getId());
			}
			
		};
		
		Runnable r2 = ()->{
			for (int i = 0; i < 10; i++) {
				System.out.println("Task4"+"\n"+Thread.activeCount()+"\n"+Thread.currentThread().getName()+"\n"+Thread.currentThread().getId());	
			}
		};
		
		Thread t1 = new Thread(r1,"Ramu");
		Thread t2 = new Thread(r2,"Remo");
		t1.start();
		t1.join();
		t2.start();
		
	}

}
