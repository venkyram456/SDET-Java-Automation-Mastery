package breaklabels;

public class Label2 {

	public static void main(String[] args) {
		int[][] sensors = {
			    {15, 22, 18},
			    {12, -5, 30},   // Skip this row (Normal Negative)
			    {25, 40, -999}, // EMERGENCY: Stop everything!
			    {10, 10, 10}    // This row should never be printed
			};
		Iloop:
		for (int i = 0; i < sensors.length; i++) {
			for (int j = 0; j < sensors[i].length; j++) {
				if(sensors[i][j]<0) {
					break Iloop;
				}
				else {
					System.out.print(sensors[i][j]+ " ");
				}
				
			}
			
		}

	}

}
