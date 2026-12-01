package java_codes.MultiThreading_1;

class ANandaa
{
	static int an=0;
	
	static int an1=0;
	
	public static void increase()   //here used synchronized then method Synchronization
	{
		synchronized(ANandaa.class) {
		an++;
		
		}
		
		
		an1++;
		
	}
	
	public int getvalue1()
	{
		return this.an=an;
	}
	
	public int getvalue()
	{
		return this.an1=an1;
		
	}
}

class anan extends Thread
{
	ANandaa dem;
	
	public anan(ANandaa dem)
	{
		this.dem=dem;
	}
	
	public void run()
	{
		for(int i=0;i<10000000;i++)
		{
			
			dem.increase();
		}
	}
	
}

public class Static_Synchronization_Class_level {

	public static void main(String[] args) throws InterruptedException {
		
		ANandaa xx1 = new ANandaa();
		
		anan one = new anan(xx1);
		
		anan two = new anan(xx1);
		
		Thread.sleep(2000);
		
		one.start();
		one.join();
		one.setDaemon(true);
		two.start();
		
		System.out.println(xx1.getvalue());
		System.out.println(xx1.getvalue1());
		

	}

}
