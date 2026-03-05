package collection;

import java.util.HashSet;
import java.util.Set;

public class ForEach_Loop {

	public static void main(String[] args) {
		
		int a[]= {33,28,5,53,26};
		for(int b:a)
		{
			System.out.println(b);
		}
		
		Set<String> s=new HashSet<String>();
		s.add("Anoop");
		s.add("Arya");
		s.add("Aagneya");
		s.add("Ambili");
		s.add("Manoop");
		for(String x:s)
		{
			System.out.println(x);
		}
	}

}
