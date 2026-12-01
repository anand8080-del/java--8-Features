package java_codes.MultiThreadingCodes;

class Car extends Thread   //Thread is a class which implements a Runnable
{
	public void run()      // Abstract method inside the Runnable
	{
		for(int i=0;i<+5;i++)
		{
			System.out.println(Thread.currentThread().getName());  // which gives the current Thread name
			System.out.println(i);
			
			try
			{
				Thread.sleep(1000);
			}
			catch(InterruptedException ee)
			{
				ee.printStackTrace();
			}
		}
	}
}

public class ExtendsThrows {

	public static void main(String[] args) throws InterruptedException{
		
		Car ana= new Car();
		Car ana1 = new Car();
		
		ana.setName("First Thread");
		ana1.setName("Second Thread");
		
		ana.start();                                 // thread internally calls the run method
		ana.join();                            //after the Execution complete of first thread then start the next thread
		ana1.start();
		
		Thread.sleep(2000);

	}

}
