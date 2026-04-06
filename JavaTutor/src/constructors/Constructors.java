package constructors;

public class Constructors {
	int j;
	public static void main(String[] args) {
		Constructors cp = new Constructors(50);
		System.out.println(cp.j);
		//System.out.println(cp.a);
		
	}
	
	public Constructors() {
		
	}
	
	public Constructors(int a) {
		j = a;
	}
	

}
