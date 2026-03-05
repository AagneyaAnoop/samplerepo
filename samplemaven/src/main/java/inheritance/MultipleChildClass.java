package inheritance;

public class MultipleChildClass implements MultipleParent1, MultipleParent2 {

	public static void main(String[] args) {
		
		MultipleChildClass obj=new MultipleChildClass();
		obj.show();
		obj.sum();
		obj.mul();

	}
	
	public void show()
	{
		System.out.println("The sum and mul are: ");
	}

	@Override
	public void mul() {
		int a=25;
		int b=10;
		int c=a*b;
		System.out.println(c);
		
	}

	@Override
	public void sum() {
		int a=100;
		int b=500;
		int c=a+b;
		System.out.println(c);
		
	}

}
