package collection;

import java.util.HashSet;
import java.util.Set;

public class Non_GenericSetMethods {

	public static void main(String[] args) {

		Set ngs = new HashSet();
		ngs.add("33");
		ngs.add("Anoop");
		ngs.add(5.6f);
		ngs.add("Aagneya");
		ngs.add(28);
		ngs.add("Arya");
		ngs.add(true);
		System.out.println(ngs);
		
		Set ngs1 = new HashSet();
		ngs1.add("Ambili");
		ngs1.add(53);
		ngs1.add("Manoop");
		ngs1.add(27);
		System.out.println(ngs1);
		
		ngs.addAll(ngs1);
		System.out.println(ngs);
		
		System.out.println(ngs1.contains(53));
		System.out.println(ngs.containsAll(ngs1));
		
		System.out.println(ngs.size());
		System.out.println(ngs1.isEmpty());
		
		ngs.remove(53);
		System.out.println(ngs);
		ngs.removeAll(ngs1);
		System.out.println(ngs);
		
		ngs1.clear();
		System.out.println(ngs1);

	}

}
