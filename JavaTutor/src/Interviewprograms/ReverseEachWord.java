package Interviewprograms;

public class ReverseEachWord {

	public static void main(String[] args) {
		// reversing each word and output is ysae  si  avaj 
		String word = "java is easy";
		String input[] = word.split(" ");//y s a e s i a v a j
		StringBuilder rev = new StringBuilder(word);
		
		String reverse = rev.reverse().toString();
		System.out.println(reverse);
//		for (int i = input.length-1; i>=0; i--) {
//			char ch[] = input[i].toCharArray();
//			for (int j = ch.length-1; j>=0 ; j--) {
//				System.out.print(ch[j]+" ");
//				}
			
	//}

	}

}
