
public class TestingStackAndHeapMemory {

	public static void main(String[] args) {
		//new TestingStackAndHeapMemory().add(1);
		// to increase the memory for Heap ,Right click on program->go to Run as->Run configuration-> arguments->vm arguments set -Xms8000m
		int size = 10;
		for (int i = 0; i <Integer.MAX_VALUE; i++) {
			int[] arr = new int[size];
			size *= 2;
			System.out.println(size);
			
		}
		

	}
	
	// to increase the memory for stack ,Right click on program->go to Run as->Run configuration-> arguments->vm arguments set -Xss5m
	
//	public void add(int i ) {
//		System.out.println(i);;
//		i++;
//		add(i);
//	}

}
