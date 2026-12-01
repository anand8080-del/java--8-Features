package java_codes;
            //this is the best example of an Single inheritance//
            //class dog inherits the properties of Animal using extends Keyword//

class Animal
{
	public void eat()
	{
		System.out.println("All Animlas Are Eating Foods");
	}
	
	public void run()
	{
		System.out.println("All Animals runs a Fast");
	}
}

class Dog extends Animal
{
	public void info()
	{
		System.out.println("I am a Dog I also the part od animal");
	}
}

public class Revision2_2_7_26_Opps {

	public static void main(String[] args) {
		
		Dog d = new Dog();
		d.info();
		d.eat();
		d.run();

	}

}
