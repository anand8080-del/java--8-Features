package java_codes.oops6;

abstract class Vehicle 
{
	int no_of_tyres;
	
	public void display()   // concrete method 
	{
		System.out.println("number of tyres in car: "+ no_of_tyres);
	}
	
	abstract void start();   // its always incomplete method....completed by its subclasses
	                         // its also taking compulsation to another subclass methods to create start method 
}



class Car extends Vehicle

{
	void start()
	{
		no_of_tyres=4;
		System.out.println("the car started with the help of an key");
	}
	
}

class Schooter extends Vehicle 
{
	void start()
	{
		no_of_tyres=2;
		System.out.println("the Schooter start with the help of an kick");
	}
}

public class AbstractionEx1 {

	public static void main(String[] args) {
		
		Vehicle xx = new Car();
		
		xx.start();
		xx.display();
		
		System.out.println();
		
		Vehicle xy = new Schooter();
		
		xy.start();
		xy.display();
		

	}

}
