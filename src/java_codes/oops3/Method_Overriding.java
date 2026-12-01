package java_codes.oops3;

             //            SIMPLE EXAMPLE OF METHOD OVERRIDDING                         //
                          // RULES OR CONDITIONS REFFR IN  NOTEBOOKS
class Parent
{
	//     METHOD OVERRIDDEN : CHANGING METHOD
	public void m1()
	{
		System.out.println("this is a cycle ");
	}
}

class Child extends Parent
{
	//    METHOD OVERRIDDING : WHO CHANGED METHOD
	public void m1()
	{
		System.out.println("this is a motor cycle ");
	}
}

public class Method_Overriding {

	public static void main(String[] args) {
		
           Child xx = new Child();
           xx.m1();
	}

}
