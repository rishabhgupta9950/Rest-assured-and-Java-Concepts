package javaProgrammingConcepts;

//class ABC {
//	final static int a = 100;
//	static void m1() {
//		System.out.println(a);
//	}
//}
//
//class XYZ extends ABC {
//	final static void m1() {
//		System.out.println("This is a static method");
//	}
//}

public class FinalStatic {
	
	final static int a = 100;
	static final int b = 200;
	
	final static void m1() {
		System.out.println("This is a static method from m1");
	}
	
	final void m2() {
		System.out.println("This is a method from m2");
	}

	public static void main(String[] args) {
		
		System.out.println(a);
		m1();

		FinalStatic fs = new FinalStatic();
		
		System.out.println(fs.b);
		fs.m2();
	}

}
