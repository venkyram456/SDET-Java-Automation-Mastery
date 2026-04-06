package Interviewprograms;

import java.util.ArrayList;
;

public class DuplicateCharactersInString {

	public static void main(String[] args) {
		String dup = "mississippi";
		char ch[] = dup.toCharArray();
		ArrayList<Character> charList = new ArrayList<>();
		for (char c : ch) {
		    charList.add(c);
		}
		char highestWord = ' ';
		int max = 0;
		while(!charList.isEmpty()) {
			char target = charList.get(0);
			int count = 0;
			int maxCount = 0;
			for (int i = 0; i < charList.size(); i++) {
				if(target==charList.get(i)) {
					count++;
					
					charList.remove(i);
					i--;
				}
				
			}
			if(count>2) {
				//max = count;
				highestWord = target;
				System.out.println("character "+highestWord+" repeats "+count+" times");
			}
			
		}
		
		
	}
	}

