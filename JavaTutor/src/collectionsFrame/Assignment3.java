package collectionsFrame;

import java.util.ArrayList;
import java.util.Arrays;

public class Assignment3 {

	public static void main(String[] args) {
		ArrayList<String> list = new ArrayList<>(Arrays.asList(
				"baby", "ball", "soap", "baby", "shampoo", "chalk", "soap", "makeup", "baby", "lotion"));
		String highestWord = "";
		int max = 0;
	while(!list.isEmpty()) {
		String target = list.get(0);
		int count = 0;
		
		
		for (int i = 0; i <list.size(); i++) {
			if(target.equals(list.get(i))) {
				count++;
				list.remove(i);
			}
			
		}
		if(count>max) {
			max = count;
			highestWord = target;
			
			
		}
		
	}
		
	System.out.println("word : "+highestWord+" repeatd "+max+" time ");
			        
	}

}
