package Interviewprograms;

public class StringCompress {

	public static void main(String[] args) {
		String input = "aaabbcccaade";
	       System.out.println("String before compress "+input);
	        System.out.println("String after compress "+compress(input));
	    }
	    
	    public static String compress(String str){
	        if(str==null||str.isEmpty()){
	            return "";
	        }
	    StringBuilder com = new StringBuilder();
	    int count = 1;
	    for(int i=0;i<str.length();i++){
	        if(i+1<str.length()&& str.charAt(i)==str.charAt(i+1)){
	            count++;
	        }
	        else{
	            com.append(str.charAt(i));
	            com.append(count);
	            count =1;
	        }
	    }
	    return com.toString();
	    }
	    
	    
	}
