package switchexpression;

public class SwitchExpressionProgram {

	public static void main(String[] args) {
		int num = 10;
		String result = "";
		result = switch(Integer.compare(num, 0)) {
		case 1->(num%2==0)?"positvie and even":"postive and odd";
	    case -1-> "negative";
		case 0->"zero";
		default -> throw new IllegalArgumentException("Unexpected value: " + Integer.compare(num, 0));
		};
		
		System.out.printf("the give number %d is %s",num,result);
		
		
		
		
		
		
		
		
		
		
		
		
		
		
//		switch(Integer.compare(num, 0)) {
//		case 1:
//			System.out.println("postive");
//			break;
//		case -1:
//			System.out.println("negative");
//			break;
//		case 0:
//			System.out.println("zero");
//			break;

	//}
	}

}
