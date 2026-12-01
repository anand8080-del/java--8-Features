package java_codes.oops6;

abstract class Test1
{
	public void m1()  //concrete method
	{
		System.out.println("tis is the concrete method in Abstract class");
	}
	
	public  abstract void m2();  // if you have to not write abstract method to be a public  
}

interface test2
{
	void m3();   // its having by default abstarct method like public abstract voidm3()
	
	public abstract void pay();    // like this 
}

class UpIpayment implements test2

{
	public void m3()
	{
		System.out.println("abstract method implemented with the help of an subclass");

	}
	
	public void pay()
	{
		System.out.println("pay using a UPI payment ");
	}
	
}

public class Interface {

	public static void main(String[] args) {
	
		test2 xx = new UpIpayment();
		xx.pay();
		xx.m3();
		
		System.out.println();
		
		UpIpayment xy = new UpIpayment();
		xy.pay();
		xy.m3();
		
		

	}

}
