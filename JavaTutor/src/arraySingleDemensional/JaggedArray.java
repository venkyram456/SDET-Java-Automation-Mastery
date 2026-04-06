package arraySingleDemensional;

public class JaggedArray {

	public static void main(String[] args) {
		
		int jaggedArray[][] = {
				{45,46,41},
				{55,67,45,67,78},
				{33,22,11,66}
		};
		
		for(int i=0;i<jaggedArray.length;i++) {
			for(int j=0;j<jaggedArray[i].length;j++) {
				System.out.print(jaggedArray[i][j] + " ");
			}
			System.out.println();
		}
	}

}
