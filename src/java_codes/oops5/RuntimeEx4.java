package java_codes.oops5;


class Animallll
{
	protected void m1() {
		 System.out.println("its the example of an Access modifier");
	}
}

class Animallll1 extends Animallll
{
	public void m1()
	{
		System.out.println("heyy its example of an Acsess security level ");
	}
}

public class RuntimeEx4 {

	public static void main(String[] args) {
		
           Animallll xx = new Animallll1();
           xx.m1();
	}

}
