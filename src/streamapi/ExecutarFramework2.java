package streamapi;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

import java_codes.String_class.String3Buffer;

public class ExecutarFramework2 {

	public static void main(String[] args) throws InterruptedException, ExecutionException {
		
		ExecutorService x1 = Executors.newCachedThreadPool();
		ExecutorService x2 = Executors.newCachedThreadPool();
		
		Future<String> aa = x1.submit(() -> {return new String("Anand");});
		
		Future<?> f2 = x1.submit(() -> {
			
			for(int i=0;i<=10;i++)
			{
				System.out.println(i);
			}
		});
		
		x1.shutdown();
		
		Future<String> v3 = x2.submit((() ->{
			
			for(int i=0;i<10;i++)
			{
				System.out.println(i);
			}
			
		}),"task is completed");
		
		
		x2.shutdown();
		
		System.out.println(aa.get());
		
		System.out.println(v3.get());
		
	}
}
