package accessmodifiers;

public class Access1 {

	public void display1()
	{
		System.out.println("public AS");
	}
	
	private void display2()
	{
		System.out.println("private AS");
	}
	
	protected void display3()
	{
		System.out.println("protected AS");
	}
	
	void display4()
	{
		System.out.println("default AS");
	}
	
	public static void main(String[] args) {
		
		Access1 obj=new Access1();
		obj.display1();
		obj.display2();
		obj.display3();
		obj.display4();
	}

}
