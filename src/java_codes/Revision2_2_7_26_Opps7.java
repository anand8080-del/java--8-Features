package java_codes;
                   //Abstraction//
abstract class Vehicle
{
     int no_of_tyres;
     
     public void display()
     {
    	 System.out.println("vehicles which having very important to Transport");
     }
     
     abstract void start();   // this is the  incomplete method you need to extend with class and complete this method
                             // if you extend this class then complesation to complete behaviour of Abstract method
}

class Car extends Vehicle
{
	
	@Override
	void start() {
		System.out.println("you have Ready to start Car");
		
	}
	
}



class Schooter extends Vehicle
{
	
	void start() {
		System.out.println("you have ready to start the Schooter");
	}
}


public class Revision2_2_7_26_Opps7 {

	public static void main(String[] args) {

		//its not possible to create Object of abstrsct class becouse its having incomplete methods 
		//Object Creation needs complete behaviour of class
		
		Vehicle cc = new Car();
		cc.display();
		cc.start();
		
		System.out.println("============================================");
		
		Vehicle cc1 = new Schooter();
		cc1.display();
		cc1.start();
		
		
		
	}

}
