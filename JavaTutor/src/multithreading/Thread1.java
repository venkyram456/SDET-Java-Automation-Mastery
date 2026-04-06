package multithreading;

public class Thread1 {

	public static void main(String[] args) {
		
		Remo t1 = new Remo("venky");
		t1.start();
		
	}
}

class Remo extends Thread{
	
	public Remo(String name) {
		super(name);
	}
	
	public void run() {
		System.out.println("Task1"+"\n"+Thread.activeCount()+"\n"+Thread.currentThread().getName()+"\n"+Thread.currentThread().getId());
	}
	
}
