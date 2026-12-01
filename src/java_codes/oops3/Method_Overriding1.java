package java_codes.oops3;
class A{
	
       }
class B extends A{
	
	
                }
class P
{
	public A m1()
	{
		System.out.println("it is example of coaxial allowed");
		return new A();
		
	}
}

class Q extends P
{
	public B m1()
	{
		System.out.println("its example of coaxial example");
		return new B();
		
	}
}

public class Method_Overriding1 {

	public static void main(String[] args) {
		// RULE N0:5:CO-AXIAL METHOD  : RETURN TYPE ALSO SAME IF DIFFERANT THEN COAXIAL ALLOWED
		
		Q xx = new Q();
		xx.m1();

	}

}
