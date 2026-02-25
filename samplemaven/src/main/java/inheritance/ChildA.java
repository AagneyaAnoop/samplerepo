package inheritance;

public class ChildA extends HierarchialParent {
	
	public void firstChild()
	{
		System.out.println("I am first child");
	}

	public static void main(String[] args) {
		ChildA obj=new ChildA();
		obj.hierarchial();
		obj.firstChild();
	}

}
