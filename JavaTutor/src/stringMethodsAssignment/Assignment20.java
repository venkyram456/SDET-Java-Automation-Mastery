package stringMethodsAssignment;

public class Assignment20 {

	public static void main(String[] args) {
	 String input1 = "New York";
	 String input2 = "NWYR";
	 
	 String input11[] = input1.split("");
	 String input21[] = input2.split("");
	 
	 String output = "";
	 
	 for (int i = 0; i < input11.length; i++) {
		if(input2.toUpperCase().contains(input11[i].toUpperCase())) {
			output += input11[i];
		}
		else {
			output += "+";
		}
		
		
	}
	 System.out.println(output);

	}

}
