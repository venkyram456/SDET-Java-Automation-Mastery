package lambaexpressions;

public class FunctionalProgramming {

	public static void main(String[] args) {

		Car eng = () -> "venky";
		System.out.println("La,mbda Expression");
		System.out.println("Second lambda");
	    System.out.println(eng.drive());
	}
}


interface Car{

	public String drive();
}