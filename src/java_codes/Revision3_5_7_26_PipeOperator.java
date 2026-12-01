package java_codes;

class AgeNotValidException1 extends Exception
{
	
	public AgeNotValidException1(String message)
	{
		super("age neet tak reee");  // inside the parent Exception object.
		System.out.println(message);
	}
}

class NameNotValidException1 extends Exception
{
	
	public NameNotValidException1(String message)
	{
		super("name neet tak reee.......");     //inside the parent Exception object.
		System.out.println(message);
	}
}

class CriminialFoundException1 extends Exception
{
	
	public CriminialFoundException1(String message)
	{
		super("your are a criminial.......");   //inside the parent Exception object.
		System.out.println(message);
	}
	
}

class Election1
{
	int age;
	String name;
	boolean criminial;
	
	public Election1(int age , String name,boolean criminial)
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
				throw new AgeNotValidException1("your age is not valid");  // its only for the hint message to developer
			}
             if(name.length()<=2)
			{
				throw new NameNotValidException1("incorrect name");
			}
			if(criminial==true)
			{
				throw new CriminialFoundException1("criminials not allowed the voting...");
			}
			
			else {
				
				System.out.println("your Elligible for the Voting");
			}
		}
		
		catch(AgeNotValidException1 | NameNotValidException1 | CriminialFoundException1  ee )
		{
			//CATCH(THROWABLE EE) THEN NO NEED TO HANDLE CHILD EXCEPTIONS IF YOU HANDLE ROOT EXCEPTION THAT MEANS PARENTS EXCEPTION
			
			// inside the pipe operator always write a brother level that means same level Exceptions 
			// dont write here parent child Exceptions in pipe operator
			//if you handle root Exception no need to handle childs Exception
			System.out.println(ee);
			System.out.println(ee.getMessage());
		}
		
}

}


public class Revision3_5_7_26_PipeOperator {

	public static void main(String[] args) {
		
          Election1 A1 = new Election1(19,"A",false);
          A1.handler();
	}

}
