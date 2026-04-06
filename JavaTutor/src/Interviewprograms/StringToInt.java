package Interviewprograms;

public class StringToInt {

	public static void main(String[] args) {
		String num = "1234";
        int result = 0;
        for(int i=0;i<num.length();i++){
            char c = num.charAt(i);
            int digit = c-'0';
            result = (result*10)+digit;
        }
        
        System.out.println(result);
        System.out.println(result+1);

	}

}
