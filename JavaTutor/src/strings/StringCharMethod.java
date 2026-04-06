package strings;

public class StringCharMethod {

	public static void main(String[] args) {
		// this method is used to convert the word or sentence in string as single character and store as string array
		
		String ch = "venky is my hero";
		
		char ac[] = ch.trim().toCharArray();
		
		//System.out.print(ac.length);
		
		int count = 0;
		
		for(int i=0;i<ac.length;i++) {
			if(ac[i]=='e') {
				count++;
			}
			
		}
		System.out.println(count);
		}

	}


