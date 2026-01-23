package CodingPractice;

public class LargestAndSmallestInArray {

	public static void main(String[] args) {
		int[] arr = {12,45,21,67,99};
		
		int smallest = arr[0];
		int largest = arr[0];
		
		for(int  i = 0 ; i <= arr.length - 1 ; i++) {
			if(largest < arr[i])
				largest = arr[i];
			else if(smallest > arr[i]) 
				smallest = arr[i];
		}
		
		System.out.println("smallest number in array is : " +smallest);
		System.out.println("largest number in array is : " +largest);
	}
		
}		
		

