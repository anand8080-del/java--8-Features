package java_codes.MultiThreading_ExecutorFramework;

import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Day1 {

	public static void main(String[] args) throws InterruptedException {
		
		Runnable run = (() -> {
			try {
				Thread.sleep(2000);
			} catch (InterruptedException e) {
				
				e.printStackTrace();
			}
			int i=0;
			while(i<10)
			{
				System.out.println(Thread.currentThread().getName());
				System.out.println("hiiii ");
				i++;
			}
		});
		
		Runnable run1 = (() -> {
			
			try {
				Thread.sleep(2000);
			} catch (InterruptedException e) {
				
				e.printStackTrace();
			}
			int i=0;
			while(i<10)
			{
				System.out.println(Thread.currentThread().getName());
				System.out.println("hello");
				i++;
			}
		});
		
		Runnable run2 = (() -> {
			
			try {
				Thread.sleep(2000);
			} catch (InterruptedException e) {
				
				e.printStackTrace();
			}
			int i=0;
			
			while(i<10)
			{
				System.out.println(Thread.currentThread().getName());
				System.out.println("Byeeee");
				i++;
			}
		});
		
		Thread.sleep(1000);
		
		ExecutorService ex = Executors.newFixedThreadPool(1);
				
				
				ex.execute(run);
				List<Runnable> r1=ex.shutdownNow();
				
				ex.execute(run1);
				ex.execute(run2);
				
				//ex.shutdown();
				
				
				
				
		

	}

}
