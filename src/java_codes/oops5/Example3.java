package java_codes.oops5;

class Vehicle 
{
	public void m1(String name , int id)
	{
		System.out.println("name of vehicle bike and id is 11");
	}
	
	public void m1(int id , String name)
	{
		System.out.println("same but order is differant");
	}
}

public class Example3 {

	public static void main(String[] args) {
		
		Vehicle xx = new Vehicle();
		xx.m1(11, "nameis...");
		xx.m1("String..." , 12);

	}

}
