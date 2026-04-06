
public class Program {

	public static void main(String[] args) {
		
			String input = "Testing";//setting
			
			
			
			
			String word1 = input.substring(0, 3);
			String word2= input.substring(3,7);
			char ch[] = word1.toCharArray();
			
			
			String threeWords = "";
			
			
			for (int i = ch.length-1; i>=0; i--) {
				threeWords += String.valueOf(ch[i]);	
							}
			
			String fin = threeWords+word2;
			fin = fin.toLowerCase().replace('s', 'S');
			System.out.println(fin);
			
//			char wor[]	= 	fin.toCharArray();
//			
//			
//			for (int i = 0; i < wor.length; i++) {
//				if(wor[i]=='s') {
//					String up = String.valueOf(wor[i]).toUpperCase();
//					System.out.print(up);
//				}
//				else {
//					System.out.print(wor[i]);
//					
//				}
//				
//			}
			
				
			}
			
			

	}


