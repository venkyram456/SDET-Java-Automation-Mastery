package stringMethodsAssignment;

public class stringMethodsAssignment {

	public static void main(String[] args) {
		
		
		String input = "hello how are you reddy";
	       String word[] = input.split(" ");
	       int max = word[0].length();
	       String maximum = " ";
	       for(int i=1;i<word.length;i++){
	           if(word[i].length()>max){
	               max = word[i].length();
	               maximum = word[i];
	               
	           }
	       }
	       
	       System.out.println(maximum);
       
	        
	}

}
