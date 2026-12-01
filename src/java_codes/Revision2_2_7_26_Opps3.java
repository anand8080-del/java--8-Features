package java_codes;
                   //Super Keyword//
// Super is used for the immediate call parent class objects 
// there are three main functions of the super 
//1) acess the parent class objects 
//2) call the parent calss methods 
//3) cll the parent class constructor


// Access the Parent class veriables 
class Huindai
{
	String str ="name of Company Huindai";
	int id;
	double avg;
	
	public Huindai(int id , double avg)
	{
		System.out.println("the company huindai");
		System.out.println("the id of the company is 101023");
		System.out.println("the average of company is 30");
	}
	
	public void info()
	{
		System.out.println("the company devloped by the Shastri and thier groups");
		System.out.println("company focuses on the Average");
		
	}
	
}	

class Creata extends Huindai
{
	
	String name="name of the car is Creata";

	public Creata()
	{
		super(0,0.0);
		System.out.println("Creata is also the part of Huindai");
	}
	
	public void display()
	{
		
		super.info();
		System.out.println(name);
		System.out.println(super.str);
		
	}
}

public class Revision2_2_7_26_Opps3 {

	public static void main(String[] args) {
		
		Creata CC = new Creata();
		CC.display();

	}

}
