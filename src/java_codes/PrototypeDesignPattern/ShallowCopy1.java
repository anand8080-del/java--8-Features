package java_codes.PrototypeDesignPattern;

class Student55 implements Cloneable
{
	String name;
	int id;
	Address Add;

	
	
	public Object clone() throws CloneNotSupportedException
	{
		return super.clone();
	}
}

class Address
{
	String address;
}

public class ShallowCopy1 {

	public static void main(String[] args) throws CloneNotSupportedException {
		Student55 one = new Student55();
		Address Addr = new Address();
		Addr.address="pune";
		
		one.name="Anand";
		one.id=222;
		one.Add=Addr;
		
		System.out.println(one.name);
		System.out.println(one.id);
		System.out.println(one.Add.address);
		
		System.out.println("***********************************************");
		
		Student55 two = (Student55) one.clone();
		
		two.name="Swamii";
		two.id=123;
		two.Add.address="Mumbai";
		
		System.out.println(two.name);
		System.out.println(two.id);
		System.out.println(two.Add.address);
		
		System.out.println("*****************************************************");
		
		//changed the inner Object (shared refferance ) for Both this is known as Shallow copy.
		
		System.out.println(one.Add.address);  //Example of shallow copy

	}
}
