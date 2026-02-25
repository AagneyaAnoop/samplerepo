package inheritance;

public class MultilevelChild extends MultilevelParent {
	
	public void childclass()
	{
		System.out.println("I am child");
	}

	public static void main(String[] args) {
		MultilevelChild obj=new MultilevelChild();
		obj.childclass();
		obj.parentI();
		obj.grandparent();
	}

}
