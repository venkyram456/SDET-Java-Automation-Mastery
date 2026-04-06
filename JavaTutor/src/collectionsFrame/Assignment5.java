package collectionsFrame;

import java.util.Arrays;
import java.util.LinkedList;

public class Assignment5 {
	
	

	public static void main(String[] args) {
      
		LinkedList<Integer> list = new LinkedList<>(Arrays.asList(10, 20, 30, 40, 50));
		
	 System.out.println(list);
//		
//		int count = 0;
//		
//		for (int i = list.size()-1;  i>0; i--) {
//			count++;
//			System.out.println();
//			if(count>2) {
//				int j = list.removeLast();
//				list.addFirst(j);
//			}
//			else {
//				
//				}
//			}
//		
//		System.out.println(list);
		
		int k =2;
		for (int i = 0; i<k; i++) {
			int j = list.removeLast();
			list.addFirst(j);
			
		}
		System.out.println(list);
	}

}
