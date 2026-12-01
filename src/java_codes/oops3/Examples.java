package java_codes.oops3;

class Animall
{
	public void move()
	{
		System.out.println("Animal is moving ");
	}
	
	public void Eat()
	{
		System.out.println("Animal is eating ");
	}
}

class Dog extends Animall
{
	//@override
	public  void move()
	{
		System.out.println("i am a DoG");
	}
	
	
	public void A()
	{
		System.out.println("the name of dog is pillya   ");
	}
	
}


public class Examples {

	public static void main(String[] args) {
		
		Dog OG = new Dog();
		OG.move();
		OG.Eat();
		OG.A();
		
		
		
	}

}
