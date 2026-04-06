package superkeyword;

interface ParentMethodInterface{
	String name = "Interface venky";
}

class GrandMethodParent{
	String name = "GrandParent venky";
}

class ParentMethod extends GrandParent{
	 String name = "parent venky";
	
	public void test() {
		System.out.println("Parent class method");
		System.out.println("Rocky bhai");
	}
}

public class SuperWithMethods extends ParentMethod implements ParentMethodInterface{
	

	String name = "child venky"; 
	public static void main(String[] args) {
		
		SuperWithMethods cc = new SuperWithMethods();
		cc.dummy();
		cc.test();
	}
	
	public void dummy() {
		System.out.println(super.name);
	}
	
	public void test() {
		super.test();
		System.out.println("child class method");
		System.out.println("Bahubali");
	}

}
