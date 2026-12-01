package java_codes.MultiThreading_1;

public class VolatileKeyword {
	
	public volatile static boolean flag = true;

	public static void main(String[] args) throws InterruptedException {
		
		Thread t1 = new Thread(() -> {    // ITS THREAD T1....
			
			while(flag)
			{
				
			}
			
			//here loop is stoped
			
		});
		
		t1.start();
		
		Thread.sleep(4000);     
		                         // its Main Thread
		
		System.out.println("flag is changed ");
		
		flag = false;
		
		 //main method changes the flag true but another thread t1 it does not know 
		//the flag is changed becouse of this While loop continue Executing 
		//this is visibility problem this is solve with the help of volatile keyword 

	}

}
