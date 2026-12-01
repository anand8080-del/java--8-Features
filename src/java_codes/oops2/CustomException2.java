package java_codes.oops2;

class NumberException extends Exception
{
	public NumberException()
	{
		super("this is not be a ypunger ");
	}
}
	
	class Number2Exception extends Exception
	{
		public Number2Exception()
		{
			
		super("your age is also younger ");
	}
}



   public class CustomException2
   {
	   public static void main(String args[])
	   {
		   
		   try
		   {
			   
		   int age = 101;
		   if(age>10 && age<20)
		   {
			   throw new NumberException();
		   }
		   else if(age>20 && age<30)
		   {
			   throw new Number2Exception();
			   
		   }
		   
		   else if(age>100 && age<120)
		   {
			   throw new RuntimeException("you are veryy older baba!");
		   }
		   
		   else {
			   System.out.println("you are younger okkay/");
		   }
		   
		   }
		   
		   catch(NumberException e)
		   {
			   System.out.println(e.getMessage());
		   }
		   catch(Number2Exception e)
		   {
			   System.out.println(e.getMessage());
		   }
		   catch(RuntimeException e)
		   {
			   System.out.println(e.getMessage());
			   System.out.println(e);
		   }
	   }
   }
   