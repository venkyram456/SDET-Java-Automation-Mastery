package loopingStatements;

public class ForEach {

	public static void main(String[] args) {
		
		int[][] input1 = {
	            {1, 2, 1},
	            {9, 7, 2},
	            {7, 6, 4}
	        };

	        int[][] input2 = {
	            {2, 6, 8},
	            {0, 1, 3},
	            {1, 2, 4}
	        };
	        
	        int sum = 0;

	       for(int elemenets[] : input1) {
	    	   for(int values :elemenets ) {
	    		   //System.out.println(values);
	    		   sum += values;
	    	   }
	    	   
	       }
	       System.out.println(sum);

	}

}
