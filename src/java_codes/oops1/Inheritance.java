package java_codes.oops1;

class Animal
{
	void dog()
	{
		System.out.println("Animal is eating............");
	}
	void sleep()
	{
		System.out.println("Animal is sleepimg*******************");
	}
}
	
	class Cat extends Animal
	{
		void strugle()
		{
			System.out.println("the animals day by day strugeling thir life ");
		}
	}
// Cat inherits the properties of Animal;

public class Inheritance {

	public static void main(String[] args) {
		
        Cat ff = new Cat();
        ff.sleep();
        ff.dog();
        ff.strugle();
        
	}

}
