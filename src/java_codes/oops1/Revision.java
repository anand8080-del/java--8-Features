package java_codes.oops1;

class Parlee 
{
	public Parlee()
	{
		System.out.println("the company developed in 1990");
		System.out.println("the owner of that company is xxxxxx");
		System.out.println("the turnover of that companie is xxxxxxxxxx");
	}
}

class Marie extends Parlee
{
	public Marie()
	{
		System.out.println("its also the part of an Parle ");
		System.out.println("its more testable");
	}
}

class Magixx extends Parlee
{
	public Magixx()
	{
		System.out.println("its also the part of an parle ");
	}
}



public class Revision {

	public static void main(String[] args) {
		
		Magixx xx = new Magixx();
		Marie xy = new Marie();
		
	
        
	}

}
