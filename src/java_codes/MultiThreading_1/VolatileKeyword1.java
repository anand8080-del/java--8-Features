package java_codes.MultiThreading_1;



public class VolatileKeyword1 {     
	
	 volatile static boolean flag=true;
	 
	public static void main(String[] args) throws InterruptedException  {
		
		Thread Read= new Thread(() -> {
				
			System.out.println("Thread is start here...");
			while(flag==true)
			{
				
			}
			
			System.out.println("Thread is Stop here....");
		});
		
		Thread Write= new Thread(() -> {
			try {
				Thread.sleep(2000);
				
			}
			catch(InterruptedException ee)
			{
				ee.printStackTrace();
				
			}
			
			System.out.println("Flag is chnaged here");
			flag=false;
			
		});
		
		Read.start();
		Write.start();
		
		Thread.sleep(3000);
		
		
		
	}

}
