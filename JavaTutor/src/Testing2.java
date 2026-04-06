
public class Testing2 {

	public static void main(String[] args) {

		int[][] warehouse = {
			    {10, 20, 30},   // Clean - Print this
			    {15, -1, 40},   // Contaminated - Skip as soon as you see -1
			    {5, 12, 18},    // Clean - Print this
			    {-5, 50, 60}    // Contaminated - Skip as soon as you see -5
			};
		
		for (int i = 0; i < warehouse.length-1; i++) {
			Jloop:
			for (int j = 0; j < warehouse[i].length; j++) {
				if(warehouse[i][i]<0) {
					break Jloop;
				}
				else {
					System.out.print(warehouse[i][j]+ " ");
				}
			}
			
			
		}


	}

}
