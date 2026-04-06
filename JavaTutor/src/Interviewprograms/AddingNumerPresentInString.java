package Interviewprograms;

public class AddingNumerPresentInString {

	public static void main(String[] args) {
		String word = "a1b2c10";
        int currentnumber = 0;
        int total = 0;
        for(int i=0;i<word.length();i++){
            char ch = word.charAt(i);
            if(Character.isDigit(ch)){
               currentnumber = (currentnumber*10)+(ch-'0'); 
            }
            else{
                total += currentnumber;
                currentnumber = 0;
            }
        }
        total += currentnumber;
        System.out.println(total);

	}

}
