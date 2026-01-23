package CodingPractice;

import java.util.HashSet;

public class FindNthLargestInArray {

	public static void main(String[] args) {
		int[] arr = {10,20,90,50,78,85,79,78,85}; // sorted order is : {10,20,50,78,78,79,85,85,90}
		
		HashSet<Integer> hs = new HashSet<>();
		
		for(int num : arr) {
			hs.add(num);
		}
		
		System.out.println(hs);
		
		int n = 4;
		
		int max = Integer.MIN_VALUE;
		
		for(int i = 0 ; i < n ; i++) {
			max = Integer.MIN_VALUE;
			int index = -1;
			
			for(int j = 0 ; j < arr.length ; j++) {
				if(arr[j] > max) {
					max = arr[j];
					index = j;
				}
			}
			
			arr[index] = Integer.MIN_VALUE;
		}
		
		System.out.println(n+ " largest number in array is : " +max);
		
		

	}

}
