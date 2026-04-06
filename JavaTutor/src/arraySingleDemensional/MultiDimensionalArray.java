package arraySingleDemensional;

import java.util.Iterator;

public class MultiDimensionalArray {

	public static void main(String[] args) {

		int rowAndColoumn[][] = { {1,2,3,4,5},{6,7,8,9,10},{11,12,13,14,15}};

		int size = 0;

		for(int i=0;i<rowAndColoumn.length;i++) {
			for(int j=0;j<rowAndColoumn[i].length;j++) {
				System.out.print(rowAndColoumn[i][j] + " ");
			}
			System.out.println();
		}
		for(int s=0;s<rowAndColoumn.length;s++) {
			size += rowAndColoumn[s].length;
		}
		System.out.println("Total number of elements in array is :"+size);

	}
}


