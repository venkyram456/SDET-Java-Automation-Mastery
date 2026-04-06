package strings;

public class StringContainsWithMethod {

	public static void main(String[] args) {
		
		/*contains method is use check any letter or word is present in the string but word or letter shd be exactly same as value present in the string
		suppose if we check for wayne in contains it will say it is false because its Wayne not wayne (we have to use  " " inside to check)*/
		
		String contains = "Bruse Wayne is real Batman";
		String contains1 = "we are Going to temple";
		String contains2 = "Hello";
		
		System.out.println(contains.contains("use"));
		System.out.println(contains1.contains("G"));
		System.out.println(contains.contains("home"));
		System.out.println(contains1.contains("z"));
		System.out.println(contains2.contains("ell"));
	}

}
