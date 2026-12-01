package java_codes;
// we can handles the manual Exceptions with the help of throw Keyword
//which is handle single Exception at a time 
//once Execute the try block and then termiate
// manual Exceptions are the Exception level 




class AgeException extends Exception
{
	String message;
	public AgeException(String message)
	{
		super();
		this.message=message;
	}
}



class Age
{
	
	int age;
	
	public Age(int age)
	{
		this.age=age;
	}
	
	public void age()
	{
		try {
			
			if(age>18)
			{
				System.out.println("you are Eligible for the votee...");
			}
			else {
				
				throw new AgeException("you are not Eligible for the votee");
				
			}
		}
		catch(AgeException ee) {
			
			System.out.println("NOTE ..............."+ee);
			
		}
		
	}
}



public class Revision3_5_7_26_ManuakException {

	public static void main(String[] args) {
		
		Age An = new Age(19);
		An.age();
		
		//with the help of throw keyword you can handle costom Exceptions 
		//throw at a time handle only one Exception
	}
	
}
