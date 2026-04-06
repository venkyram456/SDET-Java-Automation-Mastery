package arraySingleDemensional;

public class Assignment1 {

	public static void main(String[] args) {
		
		int temp[] = {32, 40, 25, 42, 38, 42, 30};
		
		int max =temp[0];
		int maxIndex= 0;
		int lastDay = 0;
		
		for(int i=1;i<temp.length;i++) {
			if(temp[i]>max) {
				max = temp[i];
				maxIndex = i;
				}
			else if(temp[i]==max) {
				lastDay = i;
			}
					
				}
		System.out.println("HIghest recorded - "+max+" "+"and first day is - "+maxIndex+"and last day is "+lastDay);
			}
		

	}


