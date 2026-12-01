package multithreading;

public class Threads4 {

	public static void main(String[] args) throws InterruptedException {
		
		Thread t1 = new Thread(() -> {
			
			for(int i=0;i<=10;i++)
			{
				System.out.println(Thread.currentThread().getName());
				
			}
			
			try
			{
				Thread.sleep(5000);
			}
			catch(InterruptedException ee)
			{
				ee.printStackTrace();
			}
		});
		
		
		Thread t2 = new Thread(() -> {
			
			for(int i=0;i<=10;i++)
			{
				if(i%2==0)
				{
					System.out.println("the even number is "+i);
				}
			}
			
			try
			{
				Thread.sleep(8000);
			}
			catch(InterruptedException ee)
			{
				ee.printStackTrace();
			}
		});
		
		t1.start();
		t1.join();
		t2.start();
		
	}

}
