package java_codes.PrototypeDesignPattern;

class Car1  implements Cloneable
{
	String name;
	int model;
	Company Comp;
	
	public Object clone() throws CloneNotSupportedException
	{
		Car1 c1 = (Car1) super.clone();
		c1.Comp =(Company) this.Comp.clone();
		return c1;
	}
	
}

class Company implements Cloneable
{
	String Company_name;
	public Object clone() throws CloneNotSupportedException
	{
		return super.clone();
		
	}
}

public class DeepCopy {

	public static void main(String[] args) throws CloneNotSupportedException {
		Company cm = new Company();
		cm.Company_name="Honda";
		
		Car1 c1 = new Car1();
		c1.name="venue";
		c1.model=2022;
		c1.Comp=cm;
		
		System.out.println(c1.name);
		System.out.println(c1.model);
		System.out.println(c1.Comp.Company_name);
		
		System.out.println("*************************************************8");
		Car1 c2 = (Car1) c1.clone();
		c2.name="creata";
		c2.model=2024;
		c2.Comp.Company_name="Honda2.0";
		

		System.out.println(c2.name);
		System.out.println(c2.model);
		System.out.println(c2.Comp.Company_name);
		
		System.out.println("****************************************************");
		
		System.out.println(c2.Comp.Company_name.hashCode()==c1.Comp.Company_name.hashCode());
		System.out.println(c2.name==c1.name);
		
		
	}
}
