package java_codes.oops;


class Airoplane
{
	String name;
	double price;
	int capacity;
	
	
	
	public Airoplane()
	{
		this("djnc",2254.0,864);
		System.out.println("it is a default constructor:");
		System.out.println("**********************************************");
	}
	
	public Airoplane(String name,double price,int capacity)
	{
		
		this(10);
		this.name=name;
		this.price=price;       //using these keyword same name instance variable and constructor parameter allowed
		this.capacity=capacity;
      	System.out.println(name);
      	System.out.println(price);
      	System.out.println(capacity);
      
		
	}
	
	public Airoplane(int id)
	{
		System.out.println("Airoplane is started");
	}
	
	
}

public class ThisKeyword_inConstructor {

	public static void main(String[] args) {
		
		Airoplane aro = new Airoplane();
		
		Airoplane aro2 = new Airoplane("hawai",121521245.220,55255);
		

	}

}

