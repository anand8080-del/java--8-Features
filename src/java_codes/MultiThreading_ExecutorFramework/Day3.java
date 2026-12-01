package java_codes.MultiThreading_ExecutorFramework;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class Day3 {

	public static void main(String[] args) throws Exception {
		
		ExecutorService E1 = Executors.newFixedThreadPool(1);
		
		ExecutorService E2 = Executors.newFixedThreadPool(1);

		
		Future<String> F1 =E1.submit(() ->{return new String("ABC");});
		
//		Future<?> F2 = E1.submit(() -> {
//			for(int i=0;i<10;i++)
//			{
//			  	System.out.println("Kyy challay mgg");
//			}
//		});
		
		Future<String> F3= E2.submit((() -> {
			for(int i=0;i<10;i++)
			{
				System.out.println(i);
				i++;
			}
			
		}), "Task Complited");
		
		System.out.println(F3.get());
		System.out.println(F1.get());
		
		
	
		
		E1.shutdown();
		
		E2.shutdown();
		
		
		
		
	}
}
