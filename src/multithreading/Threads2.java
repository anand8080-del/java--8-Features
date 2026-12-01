package multithreading;

class NumberThread extends Thread
{
	public void run()
	{
	    
		for(int i=0;i<5;i++)
		{
			System.out.println(Thread.currentThread().getName());
			System.out.println(i);
		}
		
		try
		{
			Thread.sleep(8000);
		}
		catch(InterruptedException ee)
		{
			ee.printStackTrace();
		}
	}
}

public class Threads2 {

	public static void main(String[] args) throws InterruptedException{
		
		NumberThread nt = new NumberThread();
		NumberThread nt1 = new NumberThread();
		
		nt.setName("first Thread");
		nt1.setName("second Thread");
		
		Thread.sleep(5000);
		
		nt.start();
		nt.join();
		nt1.start();
		
		

	}

}
