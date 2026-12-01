package java_codes.oops6;


interface Printable 
{
	void print();  /// these line indicates the subclass of the printable this print() method behaves in another implemented class 
}

class Document implements Printable
{
	public void print()
	{
		System.out.println("this class also behaves the print method");
	}
}

class Book implements Printable
{
	public void print() {   //// apply compulsation to complete this method 
		
		System.out.println("this method behaves common behavior ");
	} 

}

public class InterfaceCommonBehaviorINDifferantClass {

	public static void main(String[] args) {
		
		Printable xx = new Document();
		xx.print();
		Printable xy = new Book();
		xx.print();
		
		

	}

}
