package abstraction;

public class AbstractionChild extends AbstractionParent{
	
	

	public static void main(String[] args) {
		AbstractionChild obj=new AbstractionChild();
		obj.display();
		obj.sum(5, 3);

	}

	@Override
	public void sum(int a, int b) {
	int c=a+b;
	System.out.println(c);
	}

	

}
