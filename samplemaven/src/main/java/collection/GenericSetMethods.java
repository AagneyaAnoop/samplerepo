package collection;

import java.util.HashSet;
import java.util.Set;

public class GenericSetMethods {

	public static void main(String[] args) {
		
		Set<String> s=new HashSet<String>();
		s.add("Apple");
		s.add("Lemon");
		s.add("Orange");
		s.add("Banana");
		System.out.println(s);
		
		Set<String> sg=new HashSet<String>();
		sg.add("Badam");
		sg.add("Cashewnut");
		sg.add("Pistha");
		System.out.println(sg);
		
		s.addAll(sg);
		System.out.println(s);
		
		System.out.println(sg.contains("Banana"));
		System.out.println(s.contains("Banana"));
		
		System.out.println(sg.containsAll(s));
		System.out.println(s.containsAll(sg));
		
		System.out.println(s.size());
		System.out.println(sg.size());
		
		System.out.println(sg.isEmpty());
		s.remove("Orange");
		System.out.println(s);
		
		s.removeAll(sg);
		System.out.println(s);
		
		System.out.println(sg.size());
		s.clear();
		System.out.println(s);
		
		
		
	}

}
