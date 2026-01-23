package CodingPractice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;

public class RemoveDuplicatesFromList {

	public static void main(String[] args) {
		//int[] num = {5,1,1,1,9,0,6,7,7};
		char[] arr = {'A','B','B','b','b','C','C'};

		HashSet<Character> hs = new HashSet<Character>();
		
		for(char x : arr) {
			hs.add(x);
		}
		
		System.out.println(hs);

	}

}
