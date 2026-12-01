package java_codes.MultiThreadingCodes;

public class WaysToCreateThreadLambda {

	public static void main(String[] args) throws InterruptedException {
		
		
		Thread t1 = new Thread(() -> {
			
			for(int i=0;i<6;i++)
			{
				System.out.println(Thread.currentThread().getName());
				System.out.println(i);
				
				try
				{
					Thread.sleep(2000);
				}
				catch(InterruptedException ee)
				{
					ee.printStackTrace();
				}
			}
			
		});
		
		
		
		Thread t2 = new Thread(() -> {
			
			for(int i=0;i<6;i++)
			{
				System.out.println(Thread.currentThread().getName());
				System.out.println(i);
				
				try
				{
					Thread.sleep(2000);
					
				}
				catch(Exception ee)
				{
					ee.printStackTrace();
				}
			}
			
		});
		
		t1.start();
		t1.join();
		t2.start();
		
		//Thread.sleep(5000);
		
		
		
		

	}

}
