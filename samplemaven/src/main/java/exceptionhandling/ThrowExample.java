package exceptionhandling;

public class ThrowExample {

	public static void main(String[] args) {

		int a=16;
		
		if(a>=18)
		{
			System.out.println("eligible to vote");
		}
		else
		{
			//System.out.println("Not eligible to vote");
			
			throw new ArithmeticException("Not eligible to vote");
		}

	}

}
