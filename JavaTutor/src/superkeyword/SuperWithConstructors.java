package superkeyword;

interface ParentConstrutorInterface{
	String name = "Interface venky";
}

class GrandConstructorParent{
	String name = "GrandParent venky";
}

class ParentConstructor extends GrandConstructorParent{
	 String name = "parent venky";
	 
	 public ParentConstructor() {
		 
	 }
	 
public ParentConstructor(int i) {
	System.out.println("value is"+i);
	
	
}
	
	public void test() {
		System.out.println("Parent class method");
		System.out.println("Rocky bhai");
	}
}


public class SuperWithConstructors extends ParentConstructor implements ParentConstrutorInterface{

	String name = "child venky"; 
	
	public SuperWithConstructors() {
		System.out.println("child default constructor");
	}
	
	public SuperWithConstructors(int i) {
		this();
		System.out.println("child constructor");
	}
	public static void main(String[] args) {
		
		SuperWithConstructors cc = new SuperWithConstructors(50);
		//cc.dummy();
		//cc.test();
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
