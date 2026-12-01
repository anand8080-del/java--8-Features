package java_codes.oops3;

class Collage1
{
	public Collage1 game()
	{
		System.out.println("heyyy its co-varient datatype");
		return new Collage1();
	}
}

class name extends Collage1
{
	public name name1()
	
	{
		System.out.println("heyyyyyyyyyyy both are covarients ");
		return new name();
	}
}
	


public class Revision {

	public static void main(String[] args) {
		
		name xx = new name();
		xx.name1();
		
	}

}
