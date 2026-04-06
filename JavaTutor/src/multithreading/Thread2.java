package multithreading;

public class Thread2 {

	public static void main(String[] args) {
		Ramu r1 = new Ramu();
		
	
		Thread t1 = new Thread(r1,"Ramu");
		t1.start();
		
		
		
	}

}

 class Ramu implements Runnable{

	@Override
	public void run() {
		System.out.println("Task2"+"\n"+Thread.activeCount()+"\n"+Thread.currentThread().getName()+"\n"+Thread.currentThread().getId());
		
	}
	 
 }