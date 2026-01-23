package CodingPractice;

import java.util.HashMap;

public class FirstNonRepeatingCharInString {

	public static void main(String[] args) {
		String s = "automation";
		//String s = "aabbccddeeff";
		
		HashMap<Character,Integer> freq = new HashMap<>();

		for(char c : s.toCharArray()) {
			freq.put(c, freq.getOrDefault(c, 0) + 1);
		}
		
		char result = '$';
		
		for(char c : s.toCharArray()) {
			if(freq.get(c) == 1) {
				result = c;
				break;
			}
		}
		
		System.out.println(result);
	}

}
