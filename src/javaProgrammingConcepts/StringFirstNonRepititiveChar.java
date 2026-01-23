package javaProgrammingConcepts;

import java.util.HashMap;

public class StringFirstNonRepititiveChar {
	
		public static void main(String[] args) {
			
//        int n = s.length();
//        for (int i = 0; i < n; ++i) {
//            boolean found = false;
//
//            for (int j = 0; j < n; ++j) {
//                if (i != j && s.charAt(i) == s.charAt(j)) {
//                    found = true;
//                    break;
//                }
//            }
//            if (!found) 
//                return s.charAt(i);
//        }
//
//        return '$';
		
		String s  = "welcome";
		
		HashMap<Character, Integer> freqmap = new HashMap<>();
		
		for(char c: s.toCharArray()) { //{'w','e','l','c','o','m','e'}
			
			freqmap.put(c, freqmap.getOrDefault(c,0) + 1);
		}
		
		char result = '$'; // if there is no non repeating character
		for(char c: s.toCharArray()) {
			
			if(freqmap.get(c)==1) {
				result = c;
				break;
			}
		}
		
		System.out.println(result);
    }
}
