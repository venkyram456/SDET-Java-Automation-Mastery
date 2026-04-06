package constructors;

public class CopyConstructor {
	String name;
	int id;
	
		
	
	public CopyConstructor(String n,int i) {
		name = n;
		id = i;
		
	}
	
	public CopyConstructor(CopyConstructor ct) {
		name = ct.name;
		id = ct.id;
		
	}

	public static void main(String[] args) {
		CopyConstructor e1 = new CopyConstructor("venky",102);
		CopyConstructor e2 = new CopyConstructor(e1);
		e2.name = "batman";
		e2.id = 203;
		e1.display();
		e2.display();
		
		
		
		

	}
	
	public void display() {
		System.out.println(id+"----"+name);
	}

}
