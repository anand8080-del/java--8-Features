package java_codes.MultiThreading_1;

class NumberPrint extends Thread
{
	public void run()
	{
		for(int i=1;i<=50;i++)
		{
			System.out.println(Thread.currentThread().getName());
			System.out.println(i);
		}
		
		try 
		{
		        Thread.sleep(5000);
			
			
			
		} catch (InterruptedException e) 
		
		{
			
			e.printStackTrace();
		}
	}
	
		
	
	
}

public class day1 {

	public static void main(String[] args) throws InterruptedException {
		
          NumberPrint xx = new NumberPrint();
          
          NumberPrint xx1 = new NumberPrint();
          
          xx.start();

          //xx.join();
          
          xx1.start();
          xx.sleep(1500);
          
          Thread.sleep(3500);
          
	}

}
