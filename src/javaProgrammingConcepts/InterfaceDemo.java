package javaProgrammingConcepts;

interface Shape {
	int length = 10;
	int width = 20;
	
	void square();
	
	default void circle() {
		System.out.println("This is circle -- default method");
	}
	
	static void rectangle() {
		System.out.println("This is rectangle -- static method");
	}
	
}

public class InterfaceDemo implements Shape {

	public static void main(String[] args) {
		
		Shape ifobj = new InterfaceDemo();
		ifobj.circle();
		ifobj.square();
		Shape.rectangle();
	}

	@Override
	public void square() {
		System.out.println(length * width);
		
	}

}
