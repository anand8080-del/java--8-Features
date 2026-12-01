package java_codes.PrototypeDesignPattern;

class Student66 implements Cloneable
{
	int collegeid;
	String name;
	String Email;
	
	public Object clone() throws CloneNotSupportedException
	{
		return super.clone();
	}
}

public class ShallowCopy {

	public static void main(String[] args) throws CloneNotSupportedException {
		
		Student66 one= new Student66();
		one.collegeid=22;
		one.name="amar";
		one.Email="amae@44";
		
		System.out.println("First Student : "+one.name);
		System.out.println("amar Email is : "+one.Email);
		System.out.println("College id is : "+one.collegeid);
		
		System.out.println("*******************************");
		
		Student66 two = (Student66)one.clone();
		two.name="Anand";
		two.Email="Anand@8080";

		System.out.println("second Student : "+two.name);
		System.out.println("anand Email is : "+two.Email);
		System.out.println("collage id is : "+two.collegeid);
		
		
		// created second refferance but it pointing to the same object
		// no need to create the different object
		
		
		
		
		
		
	}
}
