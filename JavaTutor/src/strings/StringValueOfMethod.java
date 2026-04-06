package strings;

public class StringValueOfMethod {

	public static void main(String[] args) {
		
		/* this method will convert from one data type to another if we have string then we want to convert to int then use Integer.valueof
		if we have int then we want to convert to string then use String.valueof*/
		
		String num = "786";
		int i = 456;
		String num2 = String.valueOf(i);
		int j = Integer.valueOf(num);
		System.out.println(i+num2);
	}

}
