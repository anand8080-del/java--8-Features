package java_codes.PrototypeDesignPattern;

class Student152 implements Cloneable
{
	String name;
	int id;
	Address23 Add21;
	
	public Object clone() throws CloneNotSupportedException
	{
		return super.clone();
	}
	
}
class Address23
{
	String Add;
}

public class ShallowCopy2 {

	public static void main(String[] args) throws CloneNotSupportedException {
		Address23 Add22 = new Address23();
		Add22.Add="pune";

		Student152 one = new Student152();
		one.name="ar rehman";
		one.id=123;
		one.Add21=Add22;
		
		System.out.println(one.name);
		System.out.println(one.id);
	
		System.out.println("*********************************");
		
		Student152 two = (Student152) one.clone();
		two.Add21.Add="MUmbai";
		System.out.println(two.name);
		System.out.println(two.id);
		System.out.println(two.Add21.Add);
		
		System.out.println("*********************************************");
		System.out.println(one.Add21.Add);
		
	
		System.out.println(one.Add21.Add==two.Add21.Add);
		System.out.println(one.name==two.name);
		
	}

}
