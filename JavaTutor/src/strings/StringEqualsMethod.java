package strings;

public class StringEqualsMethod {

	public static void main(String[] args) {
		
		//it is used to check the same text ,if we have same text but few letter or words in captial or small letter we cant use equal method
		
		String value1 = "venky is batman";
		String value2 = "venky is batman";
		String value3 = "*&^";
		String value4 = new String("*&^");
		
		System.out.println(value1.equals(value2));
		System.out.println(value3.equals(value4));
		
		// suppose if we want to compare other types like primitive data type then we use == 
		int i = 234;
		int j = 234;
		System.out.println(i==j);
		char m = 'j';
		char n = 'j';
		System.out.println(m==n);
		}

}
