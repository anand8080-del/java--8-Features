package java_codes.MultiThreading_ExecutorFramework;

import java.util.Arrays;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

public class Day5 {

	public static void main(String[] args) throws InterruptedException, ExecutionException {
		ScheduledExecutorService Scheduler = Executors.newSingleThreadScheduledExecutor();
		
		Runnable task = (() -> {
			System.out.println("Thread runs After 3sec For Every time");
		});
		
		Callable task1 = (() -> {
			return new String[] {"anand","Ajjj","ASSS"};
		});
		
		
		
		ScheduledFuture<String[]> res1 =  Scheduler.schedule(task1, 3,TimeUnit.SECONDS );
		
			ScheduledFuture<?> res =Scheduler.schedule(task, 3, TimeUnit.SECONDS);
		  // Scheduler.schedule(task1, 3, TimeUnit.SECONDS);
			
			
			String[] arr = res1.get();
			System.out.println(Arrays.toString(arr));
			

			
		    Scheduler.shutdown();
		    
		    
	}
}
