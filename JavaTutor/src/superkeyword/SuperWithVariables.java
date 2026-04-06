package superkeyword;

interface ParentInterface{
	String name = "Interface venky";
}

class GrandParent{
	String name = "GrandParent venky";
}

class Parent extends GrandParent{
	static String name = "parent venky";
	
	public void test() {
		System.out.println("Parent class method");
	}
}



public class SuperWithVariables extends Parent implements ParentInterface {
       String name = "child venky"; 
	public static void main(String[] args) {
		
		SuperWithVariables cc = new SuperWithVariables();
		cc.dummy();
	}
	
	public void dummy() {
		System.out.println(super.name);
	}
	
	public void test() {
		System.out.println("child class method");
	}

}
