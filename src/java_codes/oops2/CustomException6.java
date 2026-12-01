package java_codes.oops2;



 // Age not possible and exception both are the same level class | brother level class 
class Invalid extends Exception
{
	
	public Invalid()
	{
		super("heyyy your not ****************come here........!");
	}
		
}

class AgeNotPossible extends Throwable
{
	
	public AgeNotPossible(String str)
	{
		super(str);
	}
}

public class CustomException6 {

	public static void main(String[] args) {
		
		
		int age=11;
		try
		{
			if(age>9 && age <18)
			{
				throw new Invalid();
			}
			
			else if(age>=70)
			{
				throw new AgeNotPossible("heyyyyy not come here okayyyy..........!");
			}
		}
		catch( Invalid | AgeNotPossible ee)
		{
			System.out.println(ee.getMessage());
		}
		

	}

}
