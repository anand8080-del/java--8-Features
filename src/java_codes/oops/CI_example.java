package java_codes.oops;


class Flipkart
{
	private static final String String = null;
	String number;
	String pincode;
	String name;
	int cost;
	String item;
	String Aadhar_no;
	String state;
	
	public Flipkart(String number,
			        String pincode,
			        String name,
			        int cost ,
			        String item )
	
	{
		this("3252552255","maharashtra" );
		
		
		this.number=number;
		this.pincode= pincode;
		this.name = name;
		this.cost=cost;
		this.item=item;
		
	}
	
	public Flipkart(String Aadhar_no,String state)
	{
		this.number=number;
		this.pincode= pincode;
		this.name = name;
		this.cost=cost;
		this.item=item;
		this.Aadhar_no=Aadhar_no;
		this.state=state;
		
		
	}
	
	public void required_info()
	{
		System.out.println("the mobile number of client: "+number);
		System.out.println("the pincode of client is: "+pincode);
		System.out.println("the name of client is: "+name);
		System.out.println("the cost of product is: "+cost);
		System.out.println("the item of client is: "+item);
		System.out.println("the Aadhar_no of client is: "+Aadhar_no);
		System.out.println("the state of client is: "+ state);
	}
}

public class CI_example {

	public static void main(String[] args) {
		
		Flipkart Rohan = new Flipkart("9822924414","413103","anand",500,"readmi mobile" );
		
		  Rohan.required_info();
		  
	}

}
