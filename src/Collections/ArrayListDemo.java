package Collections;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ArrayListDemo {

	public static void main(String[] args) {
		ArrayList<String> al = new ArrayList<>();
		
		al.add("Rishabh");
		al.add("Shashank");
		al.add(null);
		
		System.out.println(al);
		
		al.add(1, "Rahul");
		System.out.println(al);
		
		System.out.println(al.size());
		
		String li = al.get(2);
		System.out.println(li);
		
		System.out.println(al.remove(3));
		System.out.println(al);
		
		al.add(2, "Nitin");
		System.out.println(al);
		
		al.addLast("Gaurav");
		System.out.println(al);
		
		String a1 = al.set(1, "Rishu");
		System.out.println(a1);
		
		al.addFirst("Rishabh");
		System.out.println(al);
		
		
//		for(String l : al) {
//			System.out.println(l);
//		}
		
		Iterator it = al.iterator();
		
		while(it.hasNext()) {
			System.out.println(it.next());
		}
		
		
		
		
		
		
		

	}

}
