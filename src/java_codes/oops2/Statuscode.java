package java_codes.oops2;

class UserNotException extends Exception 
{
	int Statuscode;
	public UserNotException(int Statuscode)
	{
		super("heyy Client not be registred here please check again and sure that ");
		this.Statuscode=Statuscode;
	}
	
public int m1()
{
	return this.Statuscode;
}
}

public class Statuscode {

	public static void main(String[] args) {
		int aage=74;
		try
		{
			if(aage>70)
			{
				throw new UserNotException(500);
				
			}
		}
		catch(UserNotException eeee)
		{
			System.out.println(eeee.Statuscode);
			System.out.println(eeee.getMessage());
		}
	}
}
