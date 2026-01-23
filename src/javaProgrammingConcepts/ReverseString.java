package javaProgrammingConcepts;

public class ReverseString {

	public static void main(String[] args) {
		String reverse = "Welcome";
		
//		for(int i = reverse.length()-1 ; i >= 0 ; i--) {
//			System.out.print(reverse.charAt(i));
//		}
		
//		StringBuilder sb = new StringBuilder(reverse);
//		sb.reverse();
//		
//		System.out.print(sb);
		
//		char a[] = reverse.toCharArray(); // converting string to char array type
//		
//		for(int i = a.length-1 ; i >= 0 ; i--) {
//			System.out.print(a[i]);
//		}
		
		String s = "we l c om e";
		System.out.println(s);
		
		String s1 = s.replace(" ", "");
		
		System.out.println(s1);

	}

}
