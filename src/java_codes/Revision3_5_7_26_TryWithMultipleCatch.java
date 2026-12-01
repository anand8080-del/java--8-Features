package java_codes; // TRY WITH MULTIPLE CATCH BLOCK //

// YOU ALSO WRITE multiple catch block with single try
//Example...........

class AgeNotValidException extends Exception
{
	
	public AgeNotValidException(String message)
	{
		super("age neet tak reee");  // inside the parent Exception object.
		System.out.println(message);
	}
}

class NameNotValidException extends Exception
{
	
	public NameNotValidException(String message)
	{
		super("name neet tak reee.......");     //inside the parent Exception object.
		System.out.println(message);
	}
}

class CriminialFoundException extends Exception
{
	
	public CriminialFoundException(String message)
	{
		super("your are a criminial.......");   //inside the parent Exception object.
		System.out.println(message);
	}
	
}


class Election
{
	int age;
	String name;
	boolean criminial;
	
	public Election(int age , String name,boolean criminial)
	{
		this.age=age;
		this.name=name;
		this.criminial=criminial;
	}
	
	public void handler()
	{
		try {
			
			if(age<18)
			{
				throw new AgeNotValidException("your age is not valid");  // its only for the hint message to developer
			}
             if(name.length()<=2)
			{
				throw new NameNotValidException("incorrect name");
			}
			if(criminial==true)
			{
				throw new CriminialFoundException("criminials not allowed the voting...");
			}
			
			else {
				
				System.out.println("your Elligible for the Voting");
			}
		}
		
		catch(AgeNotValidException ee)
		{
			System.out.println(ee);
			System.out.println(ee.getMessage());
		}
		catch(NameNotValidException ex)
		{
			System.out.println(ex);
			System.out.println(ex.getMessage());
			
		}
		catch(CriminialFoundException ey)
		{
			System.out.println(ey);
			System.out.println(ey.getMessage());
		}
	}
}

public class Revision3_5_7_26_TryWithMultipleCatch {
	public static void main(String[] args) {
		
		Election El = new Election(20,"Anuuuu",true);
		El.handler();
		
		
		// in case of single try block and multiple catch blocks there is handle only one Exception at a time 
		// we can handle this All Exceptions in single catch block with the help of pipe Operator
		// its also handle at a time only one Exception

	}

}
