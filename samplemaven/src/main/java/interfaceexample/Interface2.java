package interfaceexample;

public class Interface2 implements Interface1 {

	public static void main(String[] args) {
		
		Interface2 obj=new Interface2();
		/*obj.sum();
		obj.sub();*/
		obj.display();
		
		Interface1 ob=new Interface2();  //reference creation
		ob.sub();
		ob.sum();

	}

	@Override
	public void sum() {
		
		int a=4;
		int b=7;
		int c=a+b;
		System.out.println("The sum is: " + c);
		
	}

	@Override
	public void sub() {
		
		int a=20;
		int b=11;
		int c=a-b;
		System.out.println("The sub is: " + c);
		
	}
	
	public void display()
	{
		System.out.println("Aagneya Anoop");
	}

}
