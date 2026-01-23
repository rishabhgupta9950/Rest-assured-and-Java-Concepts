package CodingPractice;

public class ReverseAndPalindrome {

	public static void main(String[] args) {
		String s1 = "This is Rishabh";
		
		String s2 = "";
		
		
		for(int i = s1.length() - 1 ; i >= 0 ; --i) {
			
			s2 = s2 + s1.charAt(i);
		}
		
		System.out.println(s2);
		
		boolean isPalindrome = false;
		
		if(s1.equals(s2)) {
			isPalindrome = true;
			
		}
		System.out.println(isPalindrome);
		
		
		String s = "This is Rishabh";
		
		
//		String[] words = s.split(" ");
		
//		for(int i = s.length()-1 ; i >= 0 ; i--) {
////			System.out.print(words[i] +" ");
//			System.out.print(s.charAt(i));
//		}
//		
//		for(int i = words.length - 1 ; i >= 0 ; i--) {
//			System.out.print(words[i] +" ");
//		}
		
		//System.out.println(s);
		
		

	}

}
