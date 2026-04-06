package operators;

public class LogicalOperators {

	public static void main(String[] args) {
		
		int t = 66;
		int u = 44;
		
		System.out.println(t>=u && u<t);
		System.out.println(u+12==t || t>u);
		System.out.println(u++==45 || t>u);
		System.out.println(u>=46 && t>u);

	}

}
