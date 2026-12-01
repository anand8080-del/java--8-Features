package java_codes.MultiThreadingCodes;

class Threads implements Runnable 
{
	public void run()
	{
		for(int i=0;i<=5;i++)
		{
			System.out.println(Thread.currentThread().getName());
			System.out.println(i);
		}
	}
	
}

public class ImplementsRunnnable {

	public static void main(String[] args) throws InterruptedException {
		
		Threads a1 = new Threads();
//		Threads a2 = new Threads();  // which is implements runnable only run method in runnanle 
//		Threads a3 = new Threads();
		
		Thread s1 = new Thread(a1);
		Thread s2 = new Thread(a1);   //if you use the methods inside the thread than create the object of an Thread
		Thread s3 = new Thread(a1);
		
		s1.start();
		s1.join();
		s2.start();
		s2.join();
		s3.start();
		
		System.out.println(a1);
		
		
		
		
		
		
	
		

	}

}
