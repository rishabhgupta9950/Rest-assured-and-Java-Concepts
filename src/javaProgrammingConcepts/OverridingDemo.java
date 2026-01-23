package javaProgrammingConcepts;

class Bank {
	
	void roi() {
		System.out.println("This is a parent bank");
	}
}

class Icici extends Bank {
	
	@Override
	void roi() {
		System.out.println("This is a icici bank");
	}
}

class Idfc extends Bank {
	
	@Override
	void roi() {
		System.out.println("This is a idfc bank");
	}
}


public class OverridingDemo {

	public static void main(String[] args) {
		Bank b = new Bank();
		b.roi();
		
		Icici ic = new Icici();
		ic.roi();
		
		Idfc id = new Idfc();
		id.roi();
		
		Bank b1 = new Icici();
		b1.roi();

	}

}
