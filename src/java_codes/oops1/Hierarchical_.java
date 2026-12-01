package java_codes.oops1;

class Animalss
{
	void Dog()
	{
		System.out.println("its veg and non veg Animal");
	}
	
}

class Caat extends Animalss
{
	void Cat()
	{
		System.out.println("its having both veg and non veg");
	}
}
class Lion extends Animalss
{
	void Lion()
	{
		System.out.println("its only non veg animal");
	}
}
  // parent having multiple child classes is known as hierarchical inheritance.
// Animal is parent class and the LIon and cat is child class it inherits the properties of parent class
public class Hierarchical_ {

	public static void main(String[] args) {
		
      Lion XX = new Lion();
      XX.Lion();
      XX.Dog();
      System.out.println("*********Second child*********");
       Caat Xy = new Caat();
       Xy.Cat();
       Xy.Dog();
       
       //this id the example of hierarchical inheritance....
	}

}
