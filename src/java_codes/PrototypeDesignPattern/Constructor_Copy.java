package java_codes.PrototypeDesignPattern;

class Person
{
	String name;
	int id;
	
	public Person(String name,int id)
	{
		this.name=name;
		this.id=id;
	}
	
	public Person(Person P1)
	{
		this.name=P1.name;
		this.id=P1.id;
	}
}

public class Constructor_Copy {

	public static void main(String[] args) {
		
		Person p1 = new Person("Anand",22);
		
		Person p2 = new Person(p1);
		
		p1.name="radha";
	
		System.out.println(p1.name);
        System.out.println(p2.name);
        
        System.out.println(p1.name.hashCode()==p2.name.hashCode());
        
        //constructor copy mostly used in real wolrd programs
	}

}
