package java_codes.oops;

class Collage
{
	int roll;
	String name;
	static String state;
	public void info()
	{
		System.out.println(name );
		System.out.println(roll);
	    System.out.println(state);
	}
	
	
	public void det()
	{
		System.out.println(name );
	}
}

public class Instance_and_Static_methods {

	public static void main(String[] args) {
		
		Collage student1=new Collage();
		Collage student2 = new Collage();
		student1.roll=14;
		student1.name="anand";
		student1.state="maharashtra";
		
		
		
		student2.roll=15;         //maharashtra change value and give last value gujarat.        
		student2.name = "Anuuu";
		Collage.state = "gujarat";  //its give a latest value or final value 
		                            //static keyword cannot create their copies its provide actual value 
		                            // static keyword is unique
		                            //static variables you have to assign with the help of .class
		student1.info();
		System.out.println("*********************");
		student2.info();
		System.out.println("*********************");
		student1.det();
		//System.out.println(student1.name);
		
		
		
		
		

	}

}
