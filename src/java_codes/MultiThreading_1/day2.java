package java_codes.MultiThreading_1;

class Numberstack implements Runnable
{

	
	public void run() {
		
		for(int i=0;i<=10;i++)
		{
			System.out.println(Thread.currentThread().getName());
			System.out.println(i);
			
			try {
				Thread.sleep(2500);
				
			} 
			
			catch (InterruptedException e) {
				
				e.printStackTrace();
			}
		}

	}
	
}

public class day2 {
	
	public static void main(String[] args) throws InterruptedException 
	{
		Numberstack x = new Numberstack();  // its create for a complete task
		
		Thread t1 = new Thread(x);  //its crate for object of Thread and put task into them
		Thread t2 = new Thread(x);
		
		t1.start();
		t2.start();
		
		Thread.sleep(1500);   //main thread wait 1.5 sec after that its Execute
		
		
		
		
		
	
		
	}

}

	
