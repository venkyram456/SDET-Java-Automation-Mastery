package arraySingleDemensional;

public class Assignment2 {

	public static void main(String[] args) {
		
		String[] drinks = {"coffee", "water", "chai", "diet coke"};
		
		String min = drinks[0];
	    int minIndex = 0;
	    
	    for(int i=1;i<drinks.length;i++) {
	    	if(drinks[i].length()<min.length()) {
	    		min = drinks[i];
	    		minIndex = i;
	    		
	    	}
	    }
	    System.out.println("Smallest word is "+min+ " and its index is "+minIndex);

	}

}
