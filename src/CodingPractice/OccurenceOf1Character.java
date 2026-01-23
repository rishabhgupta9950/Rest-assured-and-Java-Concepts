package CodingPractice;

import java.util.HashMap;

public class OccurenceOf1Character {

	public static void main(String[] args) {
		String s = "MyNameIsRishabhGupta";
		char target = 'y';
		
		HashMap<Character, Integer> freq = new HashMap<Character, Integer>();
		
		for(char c : s.toCharArray()) {
			
			freq.put(c, freq.getOrDefault(c, 0) + 1);
		}
		
		System.out.println("Occurence of character : " +freq.get(target));

	}

}
