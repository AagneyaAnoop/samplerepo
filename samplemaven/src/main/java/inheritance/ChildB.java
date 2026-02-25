package inheritance;

public class ChildB extends HierarchialParent {

	public void secondChild()
	{
		System.out.println("I am second child");
	}
	
	public static void main(String[] args) {
		
		ChildB obj=new ChildB();
		obj.hierarchial();
		obj.secondChild();
	}

}
