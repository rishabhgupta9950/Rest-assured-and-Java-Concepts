package javaProgrammingConcepts;


class A {
	int aa =100;
	void show() {
		System.out.print("Hello");
	}
}

class B extends A{  // single inheritence
	int bb = 200;
	void display() {
		System.out.println(" World..");
	}
}

class C extends B {
	int cc = 300;
	void display1() {
		System.out.println(cc);
	}
		
}

public class InheritenceDemo {

	public static void main(String[] args) {
//		B b = new B();
//		System.out.println(b.aa);
//		System.out.println(b.bb);
//		b.show();
//		b.display();
		
		C c = new C();
		System.out.println(c.cc);
		c.display1();
		System.out.println(c.bb); // Multilevel inheritance
		c.display();
		System.out.println(c.aa);
		c.show();
		
		
		
		
		

	}

}
