package javaProgrammingConcepts;

class Parent {
	void show(int a) {
		System.out.println(a);
	}
}

class Child1 extends Parent {
	void display(int b) {
		System.out.println(b);
	}
}

class Child2 extends Parent {
	void print(int c) {
		System.out.println(c);
	}
}

public class HeirarchyAndMultipleInheritance {

	public static void main(String[] args) {
		Child1 c1 = new Child1();
		c1.display(200);
		c1.show(100);
	}

}
