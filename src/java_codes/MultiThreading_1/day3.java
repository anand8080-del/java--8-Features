package java_codes.MultiThreading_1;

public class day3 {

	public static void main(String[] args) throws InterruptedException {  //these is first main Thread
		          // using lamda matches the run method segnature
		
		Thread t1 = new Thread(() -> {  // These is second  thread
			
			for(int i =0;i<=1;i++)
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
		
		
		
		Thread t2 = new Thread(() -> {   // this is the third thread
			
			for(int i=0;i<=50;i++)
			{
				if(i%2==0)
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
				
				
				
				
			}
		});
		
		t1.start();
		t1.sleep(2000);
		t1.join();
		t2.start();
		
		
				

	}

}
