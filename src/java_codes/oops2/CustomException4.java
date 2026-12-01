package java_codes.oops2;

class Registration{
	
	public void entermobile(String str) throws Exception
	{
		if(str==null)
		{
			throw new NotNullMobileNumber();
		}
		else if(str.length()==10)
		{
			System.out.println("mobile number enter successfully........!");
		}
		else
		{
			throw new InvaidNumberException();
		}
	}
}

//class InvalidData extends Registration
//{
//	public void entermobile(String str) throws InvaidNumberException, NotNullMobileNumber
//	{
//		super.entermobile(str);
//	}
//}

class NotNullMobileNumber extends Exception
{
	public NotNullMobileNumber()
	{
		super("heyyy this is the errror ");
	}
	
}

class InvaidNumberException extends Exception
{
	public InvaidNumberException()
	{
		super("heyyy there is also be a exception............!");
	}
}

public class CustomException4 {
	public static void main(String args[]) throws Exception{
		
	Registration reg= new Registration();
	
	try
	{
		reg.entermobile("kqsn");
	}
	catch(NotNullMobileNumber | InvaidNumberException  ee) {
		System.out.println(ee.getMessage());
	}
		
	}
}
