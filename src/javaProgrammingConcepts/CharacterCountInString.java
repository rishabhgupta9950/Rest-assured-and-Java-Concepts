package javaProgrammingConcepts;

import java.util.HashMap;

public class CharacterCountInString {

	public static void main(String[] args) {
//		String s = "welcome";
//		
//		HashMap<Character, Integer> freq = new HashMap<>();
//		
//		for(char c : s.toCharArray()) {
//			freq.put(c, freq.getOrDefault(c, 0) +  1);
//		}
//		
//
//		for(char c : freq.keySet()) {
//			System.out.println(c +" :  " +freq.get(c));
//		}
		

		String s = "welcome";
        HashMap<Character, Integer> freqMap = new HashMap<>();

        // Count frequency of each character
        for (char c : s.toCharArray()) {
            freqMap.put(c, freqMap.getOrDefault(c,0) + 1);
        }

        // Print the frequency of each character
        for (char c : freqMap.keySet()) {
            System.out.println(c + " : " + freqMap.get(c));
        }
    }

		
		

	}
