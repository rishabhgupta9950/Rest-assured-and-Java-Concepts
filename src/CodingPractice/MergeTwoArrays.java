package CodingPractice;

import java.util.HashSet;

public class MergeTwoArrays {

	public static void main(String[] args) {
		int[] a = {1,5,8,7,9};
		int[] b = {8,9,6,4,1,2};
		
		int[] merged = new int[a.length + b.length];
		
		for(int i = 0; i < a.length ; i++) {
			merged[i] = a[i];
		}
		
		for(int i = 0; i < b.length ; i++) {
			merged[a.length + i] = b[i];
		}
		
		for(int num : merged) {
			System.out.print(" "+num);
		}
		
		HashSet<Integer> hs = new HashSet<Integer>();
		
		for(int n : merged) {
			hs.add(n);
		}
		
		System.out.println();
		System.out.println(hs); // removed duplicates

	}

}
