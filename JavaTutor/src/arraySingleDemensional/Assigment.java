package arraySingleDemensional;

public class Assigment {

	public static void main(String[] args) {
		
		
		int num[] = {10,22,1,9,35};
		
		int max = num[0];
		int maxIndex = 0;
		
		for(int i=1;i<num.length;i++) {
			if(num[i]>max) {
				max = num[i];
				maxIndex = i;
			}
			
		}
System.out.println("Highest value - "+max + "and iits index -"+maxIndex);
	}

}
