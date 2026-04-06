package multithreading;

public class Thread3 {

	public static void main(String[] args) {
		Runnable r1 = new Runnable() {

			@Override
			public void run() {
				System.out.println("Task3"+"\n"+Thread.activeCount()+"\n"+Thread.currentThread().getName()+"\n"+Thread.currentThread().getId());
				
			}
			
		};
		
		Thread t1 = new Thread(r1,"Remo");
		t1.start();
	

	}

}
