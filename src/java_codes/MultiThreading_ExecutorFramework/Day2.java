package java_codes.MultiThreading_ExecutorFramework;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Day2 {

	public static void main(String[] args) throws InterruptedException {
		
//		try (ExecutorService E1 = Executors.newFixedThreadPool(1);) {
		
		//ExecutorService E1 = Executors.newFixedThreadPool(2);  //depend on developer how many Threads used and How many time are required
		
		//ExecutorService E1 = Executors.newSingleThreadExecutor();  //required more time 
		ExecutorService E1 = Executors.newCachedThreadPool();  //Optimized time required(less time required) , Increasses the performance
		
		E1.execute(() ->{
		
			for(int i=0;i<11;i++)
			{
				try {
					Thread.sleep(1000);
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
				System.out.println(Thread.currentThread().getName());
				System.out.println("hiii");
			}
		});
		
		E1.execute(() -> {
			
			for(int i=0;i<11;i++)
			{
				try {
					Thread.sleep(1000);
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
				System.out.println(Thread.currentThread().getName());
				System.out.println("Hello");
			}
		});
		
		E1.execute(() -> {
			
			for(int i=0;i<11;i++)
			{
				try {
					Thread.sleep(1000);
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
				System.out.println(Thread.currentThread().getName());
				System.out.println("byee");
			}
		});
		
	//	}
		
		Thread.sleep(3000);
		E1.shutdown();
		
		// if i have to use try with resourse then no need of shutdown method becouse Autoclosable works in try with resource

	}

}
