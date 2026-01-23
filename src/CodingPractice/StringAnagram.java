package CodingPractice;

import java.util.Arrays;

public class StringAnagram {
	public static void main(String[] args) {
		String s1 = "listen";
		String s2 = "silent";
		
		if(s1.length() == s2.length()) {
		
		char[] s1c = s1.toCharArray();
		char[] s2c = s2.toCharArray();
		Arrays.sort(s1c);
		Arrays.sort(s2c);
		
		System.out.println(s1c);
		System.out.println(s2c);
		
		if(Arrays.equals(s1c, s2c)) {
			System.out.println("String is anagram");
		}
		else {
			System.out.println("String is not anagram");
		}

		}
		
		else {
			System.out.println("String is not anagram");
		}

	}
	
	
}
