package objects;

public class Objects {
	
	int i;
	String name;
	int d;

	public static void main(String[] args) {
		Objects t = new Objects();
		Objects t1 = new Objects(50,40);
		Objects t2 = new Objects(30,45);
		System.out.println(t.result());
		System.out.println(t1.result());
		System.out.println(t2.result());

	}
	
	public Objects() {
		i= 20;
		d = 30;
		
			}
	public Objects(int i,int d) {
		this.i = i;
		this.d = d;
		
	}
	
	public int result() {
		
		return i+d;
	}

}
