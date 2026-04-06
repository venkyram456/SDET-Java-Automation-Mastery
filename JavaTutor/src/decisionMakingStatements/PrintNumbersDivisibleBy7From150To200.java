package decisionMakingStatements;

public class PrintNumbersDivisibleBy7From150To200 {

	public static void main(String[] args) {
		int num = 154;
		while(num<=200) {
			if(num%7==0) {
				System.out.println(num);
			}
			num++;
		}

	}

}
