package Interviewprograms;

public class IntToString {

	public static void main(String[] args) {
		int num = 567;
        String result = "";
        while(num!=0){
            int digit = num%10;
            result += digit;
            num = num/10;
        }
        
        StringBuilder sb = new StringBuilder(result);
        System.out.println(sb.reverse().toString());

	}

}
