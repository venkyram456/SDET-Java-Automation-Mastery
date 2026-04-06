package strings;

public class StringAndItsObjects {

	public static void main(String[] args) {
		
		String s1 = "venky";
		String s2 = "venky";
		String obj = new String("venky");
		String obj1 = new String("venky");
		
		System.out.println(obj1==obj);
		
		
		//here java compare and checks its memory not its value inside so we need String methods to compare or perform  actions  on values inside

	}

}
