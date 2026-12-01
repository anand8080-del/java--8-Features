package java_codes.oops1;

class Vehicle 
{
	int number_of_vehicles;
	
	public Vehicle(int number_of_vehicles)
	{
		this.number_of_vehicles=number_of_vehicles;
		System.out.println("the total vehhicles developed in last two years is 1000+2000     "+2000);
		
	}
}

class Bike extends Vehicle
{
       
	public Bike()
	{
		super(10);
		System.out.println("in between 1000 are the two viller bikes");
	}
	
}

public class SuperExample2 {

	public static void main(String[] args) {
		
		Bike xx = new Bike();

	}

}
