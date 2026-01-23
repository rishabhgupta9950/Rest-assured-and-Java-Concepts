package CodingPractice;

import java.util.HashMap;

public class FrequencyCharInString {

	public static void main(String[] args) {
		String s1 = "My name is Rishabh";
		
		HashMap <Character, Integer> freq = new HashMap<>();
		
		for(char c : s1.toCharArray()) {
			freq.put(c, freq.getOrDefault(c,0) + 1);
		}
		
		for(char c : freq.keySet()) {
			System.out.print(" "+c +"="+freq.get(c)+",");
		}
		
		System.out.println();
		
		for(char c : freq.keySet()) {
			
			if(freq.get(c) > 1) {
			System.out.println(" "+c +"="+freq.get(c)+",");
			}
		}
	}

}
