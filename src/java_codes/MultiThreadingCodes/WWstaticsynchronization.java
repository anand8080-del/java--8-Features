package java_codes.MultiThreadingCodes;

class Bulb
{
	static int a=0;
	
	static int b=0;
	
	public synchronized static void increase()
	{
		Bulb.a++;
		
	    Bulb.b++;
		
	}
	
	public int getvalue()
	{
		return a;
	}
	
	public int getvalue1()
	{
		return b;
	}
}

class Anan22 extends Thread
{
	Bulb b1;
	
	public Anan22(Bulb b1)
	{
		this.b1=b1;
	}
	
	public void run()
	{
		for(int i=0;i<1000000;i++)
		{
			
		Bulb.increase();
		
		}
	}
}

public class WWstaticsynchronization {

	public static void main(String[] args) throws InterruptedException {
		
		Bulb b1 = new Bulb();
		
		Anan22 A1 = new Anan22(b1);
		
		Anan22 A2 = new Anan22(b1);
		
		Thread.sleep(2000);
		
		System.out.println(b1.getvalue());
		System.out.println(b1.getvalue1());

	}

}
