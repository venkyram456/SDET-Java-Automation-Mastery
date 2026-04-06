package newinterviewprograms;

public class NumberOfWordsInString {

	public static void main(String[] args) {
		String words = " Java is a popular programming language ";
	       String input[] = words.trim().split(" ");
	       int count =0;
	       for(int i=0;i<input.length;i++){
	           count++;
	       }
	       System.out.println("number of words in string "+count);

	}

}
