package CodingPractice;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class ConvertListToMap {

	public static void main(String[] args) {
	
		ArrayList<String> al = new ArrayList<>();
		al.add("Rishabh");
		al.add("Dipika");
		al.add("Pushkar");
		al.add("Rahul");
		
		//System.out.println(al);
		
		
		
		Map<String, Integer> map = new HashMap<>();
		 for(int i = 0 ; i < al.size() ; i++) {
			 map.put(al.get(i),al.get(i).length());
		 }
		 
		 System.out.println(map);
	}

}
