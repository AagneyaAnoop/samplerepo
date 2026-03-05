package collection;

import java.util.ArrayList;
import java.util.List;

public class GenericListMethods {

	public static void main(String[] args) {

		List<String> l=new ArrayList<String>();
		
		l.add("Red");
		l.add("Green");
		l.add("Blue");
		l.add("Red");
		System.out.println(l);
		
		System.out.println(l.get(2));
		
		l.set(1, "Pink");
		System.out.println(l);
		
		System.out.println(l.indexOf("Red"));
		System.out.println(l.lastIndexOf("Red"));
		
		l.remove(0);
		System.out.println(l);
		l.remove("Pink");
		System.out.println(l);
		
		System.out.println(l.contains("Pink"));
		System.out.println(l.contains("Blue"));
		
		System.out.println(l.isEmpty());
		System.out.println(l.size());

	}

}
