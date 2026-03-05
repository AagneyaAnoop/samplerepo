package collection;

import java.util.ArrayList;
import java.util.List;

public class NonGenericListMethods {

	public static void main(String[] args) {
		List ngl=new ArrayList();
		ngl.add("Aagneya");
		ngl.add(5.6f);
		ngl.add(17092020);
		ngl.add("A");
		ngl.add(true);
		ngl.add("Aagneya");
		System.out.println(ngl);
		
		System.out.println(ngl.get(1));
		ngl.set(3, "Anoop");
		System.out.println(ngl);
		System.out.println(ngl.indexOf(5.6f));
		System.out.println(ngl.lastIndexOf("Aagneya"));
		ngl.remove("Aagneya");
		ngl.remove(3);
		System.out.println(ngl);
		System.out.println(ngl.contains("Anoop"));
		System.out.println(ngl.isEmpty());
		System.out.println(ngl.size());

	}

}
