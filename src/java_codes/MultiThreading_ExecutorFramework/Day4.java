package java_codes.MultiThreading_ExecutorFramework;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;



public class Day4 {

	public static void main(String[] args) throws InterruptedException, ExecutionException {
		
		ExecutorService s1 = Executors.newSingleThreadExecutor();
		 
		Future<String> F1= s1.submit(() -> {return new String("ANANd");});
		
		F1.cancel(true);
		s1.shutdown();
		boolean res = F1.isCancelled();
		boolean res1= F1.isDone();
		System.out.println(res);
		System.out.println(res1);
		
		System.out.println(F1.get());
		
		s1.shutdown();
		
		

	}

}
