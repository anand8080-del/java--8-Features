package java_codes;    //interfaces//

interface NonVegAnimals
{
	void eat();
	
	
}

interface Animal11
{
	void Sound();   // inside the interfecess we can write static, default , Private methods Also
	
	void Run();    // this all methods bydefault public Abstract methods
	
	void name();
	
	public static void animal()
	{
		System.out.println("the Animals Are the veryy immportant");
	}
	
	public default void animal1()
	{
		System.out.println("this ,method shows this is the default method ");
	}
}

class Dog111 implements Animal11,NonVegAnimals  //Perfect Example of Multiple inheritance 
                                  //single child which having multiple parents is colled multiple inheritance
{

	@Override
	public void Sound() {
		System.out.println("the Sound of this dog is BHUU BHUU");
		
	}

	@Override
	public void Run() {
		System.out.println(" the Dog which having veryy fast Running");
		
	}

	@Override
	public void name() {
		System.out.println("the name of OUR dog is Maifil");
		
	}

	@Override
	public void eat() {
		
		System.out.println("Dogs Are Eating both Veg and Also the Nonveg Also");
		
	}
	
}

public class Revision2_2_7_26_Opps8 {

	public static void main(String[] args) {
		
       Animal11 A = new Dog111();
       A.animal1();
       Animal11.animal();
       A.name();
       A.Sound();
       A.Run();
      
       NonVegAnimals nva = new Dog111();
       nva.eat();
	}

}
