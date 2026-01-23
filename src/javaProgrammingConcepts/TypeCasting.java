package javaProgrammingConcepts;

public class TypeCasting {

	public static void main(String[] args) {
		int intvalue = 125;
		long longvalue = intvalue; // upcasting
		
		System.out.println(longvalue);
		
		double doublevalue = 125.555;
		float floatvalue = (float)doublevalue; // downcasting
		
		System.out.println(floatvalue);

	}

}
