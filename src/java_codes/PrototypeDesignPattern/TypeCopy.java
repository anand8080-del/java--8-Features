package java_codes.PrototypeDesignPattern;

class Book
{
	String name;
	double price;
	
}

public class TypeCopy {

	public static void main(String[] args) {
		// refferance copy in java

		Book b1 = new Book();
		b1.name="BALBHARATI";
		b1.price=102.25;
		
		Book b2 = b1;
		
		b2.name="History";
		
		System.out.println(b1.hashCode());
		System.out.println(b2.hashCode());
		
		System.out.println(b1.name);
		System.out.println(b2.name);
		
		
		//this is called as refferance copy
		//this is not be used in realworld programs
		
		// coping the reffernce(memory address) of an object , not the actual object itself
		
		//so created refferancess also point the same object
		
		//b1 created new object 
		
		// b1 and b2 are point the same object 
		
		// "=" operator copies the refferance.
		
		//works with only nonPrimitive datatypes(objects)
		
		// in primitive copies the value refferance not be a copy
		
		// refferance copy means copying the refferance(memory address) of object ,(not be a Actual Object),both refferancess point to the same object in heap memory 
		
		
	}

}
