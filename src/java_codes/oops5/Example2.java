package java_codes.oops5;
                          // type of parameters different

class Car
{
	public void m1(int i)
	{
		System.out.println("heyyyyyyyyyyyyyyyyyyyyy");
	}
	
	public void m1(String name)
	{
		System.out.println("heyyy i am not here...............");
	}
}

public class Example2 {

	public static void main(String[] args) {
		Car xx = new Car();
		xx.m1(1);
		xx.m1("heyyyyyyyyyy");
			

	}

}
