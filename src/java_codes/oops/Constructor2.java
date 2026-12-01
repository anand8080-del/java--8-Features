package java_codes.oops;

class Laptop
{
	static String name;
	int price;
	float ram;
	double version;
	static final char logo_of_laptop='A';
	//int [] servising= new int[5];
	
	public Laptop(int i,String j,float k,double l)
	{
		price=i;
		name=j;   //i,j,k,l is a local variables and assigned values to local variables 
		ram=k;
		version=l;
		
		
	System.out.println("the price of the laptop is:"+price);
	System.out.println("the name of the laptop is:"+name);
	System.out.println("the ram of the laptop is :"+ram);
	System.out.println("the version of the laptop is:"+version);
	
		
	}
	
	public Laptop()
	{
		
		System.out.println("the price of the laptop is:"+price);
		System.out.println("the name of the laptop is:"+name);
		System.out.println("the ram of the laptop is :"+ram);
		System.out.println("the version of the laptop is:"+version);
		
		System.out.println("*************************************");
		
			Laptop.anuradha();   //Static method inside constructor
			
			System.out.println("********************************");
			
			Laptop yash = new Laptop();
			yash.name="yash";
			yash.ram=1282;
			yash.price=99;
			
			// instance method inside the constructor
			
			
		
			
			
	}
	
	
	public void gamer()
	{
		System.out.println("the price of the laptop is:"+price);
		System.out.println("the name of the laptop is:"+name);
		System.out.println("the ram of the laptop is :"+ram);
		System.out.println("the version of the laptop is:"+version);
			
	
	}
	
	
	public static void anuradha()
	{
		System.out.println("fixed name of the laptop is:"+name);
		System.out.println("the logo of an laptop is:"+logo_of_laptop);
			
	}
	
	
}


public class Constructor2 {

	public static void main(String[] args) {
		
		Laptop tuff = new Laptop(200000, "Asus_tuffgaming",128,2.11);
		System.out.println("***************************************");
		Laptop tuff2= new Laptop();
		
	     tuff2.name="tuffdeveloper";
	     

		System.out.println("******************************************");
	
		tuff2.gamer();
		System.out.println("*******************************************");
		Laptop.anuradha();
		
		
		
	
		
		
		
		
		
		

	}

}
