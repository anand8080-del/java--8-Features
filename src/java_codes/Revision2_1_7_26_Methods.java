package java_codes;

class School
{
	  //there are three types of veriables and methods are very important
		//1) instance veriable or instance method
		//2)static veriable or static method
		//3)final veriables or final methods 
		
	int id;                           //instance veriable => create copys
	static String name;               //static veriables  => its provide thier Actual latest value
	final static double fee=22000.20; // final static veriable => value intialize first
	String dateOfBirth;               // instance veriables     
	
	//inside  the static method access only a static veriables
	// inside the instance methods access both static and instance veriables 
	
	public School(int id, String name , double fee, String dateOfBirth)
	{
		this.id=id;
		this.name=name;
		this.dateOfBirth=dateOfBirth;
		
	}
	
	public void Instance()     // instance method allow all veriables 
	{
		System.out.println(name);
		System.out.println(id);
		System.out.println(dateOfBirth);
		System.out.println(fee);
	}
	
	public static void stat()  // its allow only the static veriables 
	{
		System.out.println(name);
		System.out.println(fee);
	}
	
	final void fin()
	{
		System.out.println(fee);
	}
	
	
	
	
	
	
}

public class Revision2_1_7_26_Methods {

	public static void main(String[] args) {

		School s1 = new School(1,"S1",22000.22,"24/07/2026");
		s1.Instance();
		System.out.println("=============================================");
		School.stat();
		System.out.println("===============================================");
		s1.fin();
		
	}

}
