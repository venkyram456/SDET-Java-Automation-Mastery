package newinterviewprograms;

public class CaptializeFirstLetters {

	public static void main(String[] args) {
		String word = "welcome to java programming";
		String input[] = word.split(" ");
		for(int i=0;i<input.length;i++) {
			char ch[] = input[i].toCharArray();
			for(int j=0;j<ch.length;j++) {
				if(j==0) {
					int cap = ch[j]-32;
					System.out.print((char)cap);
				}
				else {
					System.out.print(ch[j]);
				}
			}
			System.out.print(" ");
		}

	}

}
