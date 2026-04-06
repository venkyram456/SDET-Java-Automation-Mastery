package Interviewprograms;

import java.util.HashMap;
import java.util.Map;

public class OccuranceOfCharactersusingMap {

	public static void main(String[] args) {
		String input = "automation";
		Map<Character, Integer> charMap = new HashMap<>();

		for (char ch : input.toCharArray()) {
		    if (charMap.containsKey(ch)) {
		        // If char is already present, increment its count
		        charMap.put(ch, charMap.get(ch) + 1);
		    } else {
		        // If char is new, add it with count 1
		        charMap.put(ch, 1);
		    }
		}
		System.out.println(charMap);

	}

}
