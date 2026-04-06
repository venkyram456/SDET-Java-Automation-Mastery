package finalkeyword;

public class FinalWithObjects {

	public static void main(String[] args) {
		final StringBuilder sb = new StringBuilder("venky");
		//sb = new StringBuilder();// it is same as variable we cant change the object but we cant use object to call methods or perform another actions
System.out.println(sb.append("vikram"));
	}

}
