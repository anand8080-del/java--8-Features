package java_codes.oops;


class Railway
{
	String name;
	int ticke_price;
	char a;
	
	public Railway(String name,int ticke_price,char a)
	{
		this.a='1';
		this.name="shiva";     //always give same name parameter
		                      // use this keyword but execution time give all values
		this.ticke_price=2522;
		
	}
	
	public void anand()
	{
		System.out.println(a);
		System.out.println(name);
		System.out.println(ticke_price);
	}
	
}


public class Constructor_Injection {

	public static void main(String[] args) {
		//use this keyword but parameter and its assigned values put always same 

		Railway Rail = new Railway("shivaa",3534,'a');
		  Rail.anand();
		
		
	}

}
