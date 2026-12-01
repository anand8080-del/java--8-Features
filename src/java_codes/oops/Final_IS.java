package java_codes.oops;

public class Final_IS {

	public static void main(String[] args) {
		
		Apartment A = new Apartment();
		Apartment B = new Apartment();
		A.flat_no=1;
		A.name="anand";
		
		B.flat_no=2;
		B.name= "samadhan";
		//B.state="gujrat"; we have to use final keyword then you do not change value in main method
		// as a static we have to change value in main method
		//A.info2();
		A.info();
		//A.info2();
		B.info();
		Apartment.info2();    // its belongs class also;
		
	
		
	}

}

class Apartment
{
	int flat_no;
	String name;
	static final String state ="maharashtra";
	
	
	//instance method
	
	public void info()
	{
		System.out.println(flat_no);
		System.out.println(name);
	//	System.out.println(state);
		
		
		
		}
	// Static method: 
	
	    public static void info2()
	    {
	    	
	   // 	System.out.println("RIDDHI SIDDHI APARTMENT");
	   	
	  	System.out.println(state);
	  	
	  	
	    	// it access only Static variable like state
	    	
	
	}
	
}
