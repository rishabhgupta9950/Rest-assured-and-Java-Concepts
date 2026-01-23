 package CodingPractice;

public class CountVowelsAndConsonants {

	public static void main(String[] args) {
		String s = "welcome";
		
		s.toLowerCase();
		
		int vowels = 0;
		int consonants = 0;
		
		for(int  i = 0; i < s.length() ; i++) {
			char ch = s.charAt(i);
			if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
				vowels++;
			}
			else {
				consonants++;
			}
		}
		
		System.out.println("Vowels count is : " +vowels);
		System.out.println("Consonants count is : " +consonants);

	}

}
