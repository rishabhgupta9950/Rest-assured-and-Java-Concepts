package javaProgrammingConcepts;

import java.util.Arrays;

public class StringCode {

	public static void main(String[] args) {
		/*String s = "$15,20,55";
		
		String s2 = s.replace("$","").replace(",", "");
		System.out.println(s2);
		
		String st = "abc,123@xyz";
		
		String a[] = st.split(",");
		String b[] = st.split("@");
		st.replace(",", " ");
		System.out.println(Arrays.toString(a));
		System.out.println(Arrays.toString(b));
		System.out.println(st); */
		
//		String s1 = "welcome";
//		String s2 = "welcome";
		
//		String s1 = new String ("Welcome");
//		String s2 = new String ("Welcome");
//		
//		String s1 = "Welcome";
//		String s2 = new String ("Welcome");
		
		String s1 = new String ("Welcome");
		String s2 = s1;
		
		  
		System.out.println(s1==s2);   // true //false //false //true
		System.out.println(s1.equals(s2)); //true //true //true //true
		
		
		
		
		

	}

}
