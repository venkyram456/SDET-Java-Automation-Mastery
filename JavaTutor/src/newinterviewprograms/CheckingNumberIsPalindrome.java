package newinterviewprograms;

public class CheckingNumberIsPalindrome {

	public static void main(String[] args) {
		int num = 121;
	       int orginal = num;
	       int palidrome = 0;
	       while(num!=0){
	           int digit = num%10;
	           palidrome = (palidrome*10)+digit;
	           num = num/10;
	          }
	          System.out.println(palidrome);
	          
	       if(orginal==palidrome){
	           System.out.println("it is palindrome");
	       }
	       else{
	           System.out.println("it is not palindrome");
	       }

	}

}
