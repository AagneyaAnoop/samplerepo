package superkeyword;

public class SuperConstructorChild extends SuperConstructorParent{
	
	public SuperConstructorChild()
	{
		super(5,6);
		System.out.println("The sum");
	}

	public static void main(String[] args) {
		
		SuperConstructorChild obj=new SuperConstructorChild();
		
	}

}
