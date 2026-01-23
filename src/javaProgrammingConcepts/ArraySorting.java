package javaProgrammingConcepts;

import java.util.Arrays;

public class ArraySorting {

	public static void main(String[] args) {
		
		int[] a = {20,10,40,30,100,90};
		
		Arrays.sort(a);
		
//		for(int i = 0; i <= a.length ; i++) {
//			
//			if(a[i]>a[i+1]) {
//				a[i] = a[i+1];
//			}
//	
//			
//		}
		
		for(int i = 0 ; i <= a.length -1 ; i++) {
			System.out.print(a[i]);
			System.out.print(",");
		}
		
		
		

	}

}
