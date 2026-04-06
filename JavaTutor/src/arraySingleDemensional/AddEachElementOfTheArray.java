package arraySingleDemensional;

public class AddEachElementOfTheArray {

	public static void main(String[] args) {
		
		
		int elements[][] = {
				
				{1,2,1},
				{9,7,2},
				{7,6,4}
		};
		
		int elements1[][] = {
				{2,6,8},
				{0,1,3},
				{1,2,4}
		};
		
		//int output[][] = {{elements.length}};
		
		for(int i =0;i<elements.length;i++) {
			for(int j=0;j<elements[i].length;j++) {
				System.out.print(elements[i][j]+elements1[i][j] + " ");
			
			}
			System.out.println(" ");
			
			
		}
		
		
		
		
	}
}
		
		
		
		
		
		
		
	

	
