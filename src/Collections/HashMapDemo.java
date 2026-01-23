package Collections;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map.Entry;

public class HashMapDemo {

	public static void main(String[] args) {

		HashMap<Integer, String> mymap = new HashMap<>();
		mymap.put(101, "Rishabh");
		mymap.put(102, "Shashank");
		mymap.put(103, "Gaurav");
		mymap.put(104, "Amit");
		mymap.put(105, "Rahul");
		mymap.put(null,"Rishabh");
		mymap.put(null, "Rish");
		
//		System.out.println(mymap);
//		System.out.println(mymap.size());
//		System.out.println(mymap.get(103));
		
		System.out.println(mymap.keySet());
		for(Object k:mymap.keySet()) {
			System.out.println(k+"     "+mymap.get(k));
		}
		
		
		
//		Iterator<Entry<Integer,String>> it =  mymap.entrySet().iterator();
//		while(it.hasNext()) {
//			System.out.println(it.next());
//		}
	}

}
