package java_codes;  //throws Keyword//

class Info 
{
	String name;
	
	public Info(String name)
	{
		this.name=name;
	}
	
	public void inff() throws Exception
	{
		if(name.length()>=2)
		{
			System.out.println("you are Eligible for the vote....");
		}
		else {
			System.out.println("name neet tak reee...");
		}
		
	}
}

public class Revision3_5_7_26_ThrowsKeyword {

	public static void main(String[] args)   {
		
		// if you call this methods to declare this Exception in main method 
		// two ways to handle this Exception Declare throws Exception in main method or Suround by Try and catch blok Riskey code
		
		Info i = new Info("ohh");
		try 
		{
			i.inff();
		} 
		
		catch (Exception e) 
		{	
             System.out.println(e);
		}
	}

}
