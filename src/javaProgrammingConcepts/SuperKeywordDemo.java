package javaProgrammingConcepts;

class Animal {
	String color = "White";
	
	void m1() {
		System.out.println("This colour is white...");
	}
}

class Dog extends Animal {
	String color = "Black";
	
	void display() {
		System.out.println(super.color);
		super.m1();
	}
}

public class SuperKeywordDemo {

	public static void main(String[] args) {
		Dog d = new Dog();
		d.display();

	}

}
