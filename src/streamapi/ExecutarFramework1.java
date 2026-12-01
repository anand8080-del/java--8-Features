package streamapi;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ExecutarFramework1 {

	public static void main(String[] args) {
		//write the multiple tasks on Single Thread
		
		Runnable run1 = (() -> {
			
			try {
				Thread.sleep(1000);
			}
			catch (InterruptedException e) {
				
				e.printStackTrace();
			}
			
			for(int i=1;i<=10;i++)
			{
				System.out.println(2*i);
			}
			
		});
		
		
		
		Runnable run2 = (() -> {
			
			try {
				
				Thread.sleep(1000);
				
			} catch (InterruptedException e2) {
				
				e2.printStackTrace();
			}
			
			for(int i=1;i<=10;i++)
			{
				System.out.println(i*3);
			}
		});
		
		
		Runnable run3 = (() -> {
			
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e3) {
				
				e3.printStackTrace();
			}
			
			for(int i=1;i<=10;i++)
			{
				System.out.println(i*4);
			}
			
		});
		
         // only one thread created here and all tasks are done on this thread		
		ExecutorService s1 = Executors.newFixedThreadPool(2);
		s1.execute(run1);
		s1.execute(run2);
		s1.execute(run3);
		
		s1.shutdown();
		

	}

}
