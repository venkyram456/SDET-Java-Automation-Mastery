package practicedemo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.TreeSet;

public class Ass {

	public static void main(String[] args) {

		int a[][] = {{1,2,1},{9,7,2},{7,6,4}};
		int b[][] = {{2,6,8,6},{0,1,3,9,7},{7,2,0},{8,3}};
		
		ArrayList<ArrayList<Integer>> list = new ArrayList<>();
		for(int i = 0; i < 2; i++) {
		    list.add(new ArrayList<>());
		}
		list.get(0).add(2);
		list.get(0).add(3);
		list.get(1).add(4);
		list.get(1).add(5);
		
		System.out.println(list);


//		TreeSet<Integer> common = new TreeSet<>();
//		TreeSet<Integer> elementsInA = new TreeSet<>();
//
//
//		for (int[] row : a) {
//			for (int col : row) {
//				elementsInA.add(col);
//			}
//		}
//
//		for (int[] row : b) {
//			for (int col : row) {
//				if(elementsInA.contains(col)) {
//					common.add(col);
//				}
//			}
//
//
//
//
//
//
//		}
//
//		System.out.println(common);
//		
////		int ad[] = {1,2,3,4,5};
////		
//		System.out.println(ad[4]);
//		
//		
//		int am[][] = new int[4][4];
//		am[0][0] = 3;
//		am[0][1] = 4;
//		am[0][2] = 5;
//		am[0][3] = 6;
//		
//		System.out.println(am[0][1]);
//		
	}







}







