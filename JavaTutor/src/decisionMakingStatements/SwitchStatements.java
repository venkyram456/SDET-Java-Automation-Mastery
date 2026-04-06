package decisionMakingStatements;

public class SwitchStatements {
	
	public static void main(String[] args) {
		int age = 5;
		switch(age) {
		case 1:
			System.out.println("first");
			break;
		case 2:
			System.out.println("second");
			break;
		case 3:
			System.out.println("Third");
			break;
			default:
				System.err.println("Fifth");
				break;
		}
	}

}
