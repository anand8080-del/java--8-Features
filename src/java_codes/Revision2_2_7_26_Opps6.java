package java_codes;
             //runtime polymorphism//

class Animal1
{
	public void info()
	{
		System.out.println("all animals are Eating");
	}
}

class Tiger extends Animal1
{
	public void info()
	{
		System.out.println("all tigers are also Eating");
	}
}

class Dog1 extends Animal1
{
	public void info()
	{
		System.out.println("dogs also Eating");
	}
}

public class Revision2_2_7_26_Opps6 {

	public static void main(String[] args) {
		
        Animal1 TT = new Tiger();
        TT.info();
        
        Animal1 T = new Dog1();
        T.info();
        
	}

}
