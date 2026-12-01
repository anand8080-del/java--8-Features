package java_codes.MultiThreading_1;

class Company
{
	int n=0;
	boolean flag= false;
	// flag=false : chance -> producer
	//flag=true : chance -> consumer
	
	synchronized public void producer_item(int n) throws InterruptedException
	{
		if(flag)
		{
			wait();   // its wait upto the produce a value 
		}
		this.n=n;
		System.out.println("Produced : "+ n);
		flag=true;
		notify();
		
	}
	
	synchronized public int Consumer_item() throws InterruptedException
	{
		if(!flag)
		{
			wait();
		}
		System.out.println("Consumed : "+ n);
		flag=false;
		notify();
		return this.n;
		
	}
}

class Producer extends Thread 
{
	Company c;
	
	public Producer(Company c)
	{
		this.c=c;
		
	}
	
	public void run() 
	{
		int i=0 ;
		while(true)
		{
			try 
			{
				c.producer_item(i);
				
				Thread.sleep(1000);
			} 
			catch (InterruptedException e) {
				
				e.printStackTrace();
			}
			
			i++;
		}
		
	}
}

class Consumer extends Thread
{
	Company c;
	
	public Consumer(Company c)
	{
		this.c=c;
		
	}
	
	public void run()
	{
		while(true)
		{
			try 
			{
				c.Consumer_item();
				Thread.sleep(2000);
			} 
			catch (InterruptedException e) {
				
				e.printStackTrace();
			}
		}
	}
	
}

public class MutualSynchronization {

	public static void main(String[] args) throws InterruptedException{
		
		Company name = new Company();
		
		Producer P = new Producer(name);
		
		Consumer C = new Consumer(name);
		
		P.start();
		C.start();
		
		Thread.sleep(3000);
		
		

	}

}
