package java_codes.oops2;

class InvalidUser extends Exception
{
	public InvalidUser(String s)
	{
       	super("invalid user");
       	System.out.println(s);
	}
}



public class CustomException {

	public static void main(String[] args) {
		
		int age =19;
		try
		{
			if(age>=18)
			{
				 throw new InvalidUser("hey user is not foundd");
			}
		}
		
		catch(InvalidUser ee)
		{
			
			System.out.println(ee.getMessage());
		}
		
	}
	
}