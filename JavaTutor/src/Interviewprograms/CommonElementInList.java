package Interviewprograms;

import java.util.ArrayList;
import java.util.Arrays;

public class CommonElementInList {

	public static void main(String[] args) {
//		ArrayList<Integer> list1 = new ArrayList<>(Arrays.asList(4,9,8,5));
//		ArrayList<Integer> list2 = new ArrayList<>(Arrays.asList(1,8,0,5,1,6));
//		
//		for (int i = 0; i < list1.size(); i++) {
//			for (int j = 0; j <list2.size(); j++) {
//				if(list1.get(i)==list2.get(j)) {
//					System.out.println(list1.get(i));
//				}
//				
//			}
//			
//		}
		ArrayList<Integer> list1 = new ArrayList<>(Arrays.asList(4,9,8,5));
	       ArrayList<Integer> list2 = new ArrayList<>(Arrays.asList(1,8,0,5,1,6));
	       
	       for(int i =0;i<list1.size();i++){
	           
	           for(int j=0;j<list2.size();j++){
	               if(list1.get(i)==list2.get(j)){
	                  System.out.println(list1.get(i));
	               }
	           }
	           
	       }
	}

}
