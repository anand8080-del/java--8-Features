package java_codes.MultiThreadingCodes;

class Door
{
	int length =0;
	
	int breadth = 0;
	
	public synchronized void Increment()
	{
		this.length++;
		
		this.breadth++;
	}
	
	public int getvalue1()
	{
		return length;
	}
	
	public int getvalue2()
	{
		return breadth;
	}
}

   class Lock extends Thread
   {
	   Door de;
	   
	   //= new Door();
	   
	   public Lock(Door de)
	   {
		   this.de=de;
	   }
	   
	   public void run()
	   {
		   for(int i=0;i<=1000;i++)
		   {
		  de.Increment(); 
	   }
	   }
   }

public class WsynchronizationMethod {

	public static void main(String[] args) throws InterruptedException{
		
		Door an = new Door();
		
		Lock l1 = new Lock(an);
		Lock l2 = new Lock(an);
		
		l1.start();
		l2.start();
		
		Thread.sleep(2000);   //provide delay is most important becouse main Thread Execute After the L1 and L2
		
		System.out.println(an.getvalue1());
		System.out.println(an.getvalue2());

	}

}
