package java_codes.oops6;


interface Vehicle1111
{
       default void info1()
	{
		
	}
	abstract void info();
}

class Prasad implements Vehicle1111
{

	@Override
	public void info() {
		
		
	}


	
	
}


class Schooter1111 extends Prasad
{
	
}


public class AbstractionEx3 {

	public static void main(String[] args) {
		
		
		
	  Vehicle1111 xx = new Schooter1111();
	xx.info();

	}

}
