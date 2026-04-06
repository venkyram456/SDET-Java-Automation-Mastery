package lambaexpressions;

public class Assignment1 {

	public static void main(String[] args) {
		reverse rev = (name) -> {
			StringBuilder sb = new StringBuilder(name);
			System.out.println(sb.reverse());
			return sb.toString();
			};
			rev.word("Lambda");
			
	
	}

}

interface reverse{
	
	String word(String name);
}
