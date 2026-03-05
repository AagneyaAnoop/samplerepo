package exceptionhandling;

public class CustomException {

	public static void main(String[] args) throws AgeException {
		int a=16;
		
		if(a>=18)
		{
			System.out.println("eligible to vote");
		}
		else
		{
			throw new AgeException("Not eligible to vote");
		}
	}

}
