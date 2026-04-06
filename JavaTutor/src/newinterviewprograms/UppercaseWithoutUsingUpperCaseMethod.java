package newinterviewprograms;

public class UppercaseWithoutUsingUpperCaseMethod {

	public static void main(String[] args) {
		String word = "java programming";
		char input[] = word.toCharArray();
		for (int i = 0; i < input.length; i++) {
			if(input[i]==' ') {
				System.out.print(" ");
			}
			else {
				int capitals = input[i]-32;
				System.out.print((char)capitals);
			}
			
		}

	}

}
