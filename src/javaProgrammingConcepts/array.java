package javaProgrammingConcepts;

public class array {

	public static void main(StringDemo[] args) {
		
		// 1-D array using for loop
		
//		int[] arr = {100,200,300,400,500};
//		
//		for(int i = 0; i<= arr.length - 1; i++) {
//			
//			System.out.println(arr[i]);
//		}
		
		// 2-D array using for loop
		
		int [][]arr = {{100,200}, {300,400}, {500,600}};
//		
//		for(int r=0; r<=arr.length-1; r++) {
//			for(int c=0; c<=arr[r].length-1; c++) {
//				System.out.print(arr[r][c] + "  ");
//			}
//			
//			System.out.println();
//		}
		
		// enhanced for loop for 2-D array 
		
		for(int y[] : arr) {
			for(int x : y) {
				System.out.print(x +"  ");
			}
			System.out.println();
		}
		
		// Heterogeneous data in array using object array
		
//		Object arr[] = {10,10.5,'R',"Welcome", true};
//		
//		for(Object x : arr) {
//			System.out.println(x);
//		}
	}

}
