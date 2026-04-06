package Interviewprograms;

public class ModifyTheString {

	public static void main(String[] args) {
		/*Change odd words to uppercase and Reverse the even words.
        input: This is a test String !!
        output: THIS si A tset STRING !!*/
		
		String word = "This is a test String";
		String input1[] = word.split(" ");
		//System.out.println(input1[1]);
		
		for (int i = 0; i < input1.length; i++) {
			if(i%2==0) {
				System.out.print(input1[i].toUpperCase()+" ");
				
			}
			else {
				
				char ch[] = input1[i].toCharArray();
				for (int j =ch.length-1; j>=0 ; j--) {
					System.out.print(ch[j]+" ");
				}
			}
			
		}

	}

}
