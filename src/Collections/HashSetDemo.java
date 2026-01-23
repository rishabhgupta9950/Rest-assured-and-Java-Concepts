package Collections;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

public class HashSetDemo {

	public static void main(String[] args) {

		HashSet myset = new HashSet();
		myset.add("Rishabh");
		myset.add(100);
		myset.add(10.5);
		myset.add('A');
		myset.add(null);
		myset.add(true);
		myset.add(true); // duplicates not allowed in set
		
		System.out.println(myset);
		
		myset.remove(null);
		System.out.println(myset);
		
		ArrayList al = new ArrayList(myset);
		System.out.println(al);
		
		al.add(2, null);
		System.out.println(al);
		
		System.out.println(al.get(3));
		
		System.out.println(myset.isEmpty());
		
		Iterator it = myset.iterator();
		
		while(it.hasNext()) {
			System.out.println(it.next());
		}
		
		myset.clear();
		System.out.println(myset.isEmpty());
		

	}

}
