package javaProgrammingConcepts;

public class CapsulationMain {

	public static void main(String[] args) {
		Capsulation cap = new Capsulation();
		
		cap.setAcc_no(100);
		System.out.println(cap.getAcc_no());
		
		cap.setName("John");
		System.out.println(cap.getName());
		
		cap.setAmount(10000.26);
		System.out.println(cap.getAmount());
		

	}

}
