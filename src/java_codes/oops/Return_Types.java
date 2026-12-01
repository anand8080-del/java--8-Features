package java_codes.oops;

class car
{
	int price;
	String name;
	char generation;
	int wheels;
	static final String chasee="modified";
	
	public void anand()
	{
		System.out.println(price);
		System.out.println(name);
		System.out.println(generation);
		System.out.println(wheels);
	}
	public static void anuradha()
	{
		System.out.println(chasee);
	}
	
	public int givevalue()
	{
		int a=10;
           return a;
				
           
	}
	
}








public class Return_Types {

	public static void main(String[] args) {
		car wagnor = new car();
		wagnor.price=220000;
		wagnor.name="wagnor top model";
		wagnor.wheels=4;
		wagnor.generation='3';
		
		//car.anuradha();
		System.out.println();
		
		

	}

}
