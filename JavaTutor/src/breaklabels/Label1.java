package breaklabels;

public class Label1 {

	public static void main(String[] args) {
		int[][] warehouse = {
			    {10, 20, 30},   // Clean - Print this
			    {15, -1, 40},   // Contaminated - Skip as soon as you see -1
			    {5, 12, 18},    // Clean - Print this
			    {-5, 50, 60}    // Contaminated - Skip as soon as you see -5
			};
		
for (int i = 0; i < warehouse.length; i++) {
	Jloop:
	for (int j = 0; j < warehouse[i].length; j++) {
		if(warehouse[i][j]<0) {
			break Jloop;
		}
		System.out.print(warehouse[i][j]+" ");
	}
	
}

	}

}
