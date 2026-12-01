package java_codes.oops5;

class Animalll
{
	public void m1()
	{
		System.out.println("heyy i am a parent class");
	}
  	
}

class Tiger extends Animalll
{
	@Override
	public void m1()
	{
		System.out.println("heyy i am also the part of an Animals ");
	}
	
}

class Lion extends Animalll
{
	public void m1()
	{
		System.out.println(" its also inherits the properties of an Animall");
	}
}

class Cow extends Animalll
{
	public void m1()
	{
		System.out.println("Cow also inherits the properties of an Animalll");
	}
}

public class RuntimeEx1 {

	public static void main(String[] args) {
		
		
		
		Animalll xy = new Tiger();
		xy.m1();
		Animalll xw = new Lion();
		xw.m1();
		Animalll xz = new Cow();
		xz.m1();
		
		

	}

}
