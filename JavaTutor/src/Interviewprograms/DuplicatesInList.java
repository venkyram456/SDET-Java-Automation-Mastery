package Interviewprograms;

import java.util.*;

public class DuplicatesInList {

	public static void main(String[] args) {
		/*5. WAP to print the repeated/duplicate elements along with its repetition count
		input: {baby, ball, soap, baby, shampoo, chalk, soap, makeup, baby, lotion}
		output: baby - 3 & soap - 2*/
		
		LinkedList<String> list = new LinkedList<>(Arrays.asList("baby","ball","soap","baby","shampoo","chalk","soap","makeup","baby","lotion"));
		//System.out.println(list.size());
		//list.remove(0);
		//System.out.println(list.size());
		
		
		while(!list.isEmpty()) {
			String target = list.get(0);
			int count = 0;
			for (int i = 0; i < list.size(); i++) {
				if(target.equalsIgnoreCase(list.get(i))) {
					count++;
					list.remove(i);
					i--;
				}
				
			}
			if(count>1) {
				System.out.println("Repeated word "+target+" and its count "+count);
			}
		}

	}

}
