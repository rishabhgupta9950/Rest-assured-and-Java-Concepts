package CodingPractice;

import java.util.Arrays;

public class ThirdLargestNoInArray {

	public static void main(String[] args) {
		int[] arr = {10,20,90,50,78,85,79};
		
		Arrays.sort(arr);
		
		for(int i = 0; i < arr.length ; i++) {
			System.out.print(arr[i] + ",");
		}
		
		System.out.println();
		System.out.println("Third Largest number in array is : " +arr[arr.length - 3]);

	}

}
