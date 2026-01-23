package javaProgrammingConcepts;

import java.util.Scanner;

public class ExceptionHandling {

	public static void main(String[] args) {
		System.out.println("Program started");
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a number:");
		int num = sc.nextInt();
		
		try {
		System.out.println(100/num);
		}
		catch(Exception e) {
			e.printStackTrace();
			System.out.println("Exception caught");
		}
		
		System.out.println("Program exit");

	}

}
