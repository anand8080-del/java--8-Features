package java_codes.MultiThreading_1;

public class Day5 {

	public static void main(String[] args) throws InterruptedException {
		
		Counter cc = new Counter();
		
		Mythread ab1 = new Mythread(cc);
		Mythread ab2 = new Mythread(cc);
		
		ab1.start();
		ab2.start();
		
		Thread.sleep(2000);
		
		System.out.println(cc.count);
		

	}

}

class Counter 
{
	int count =0;
	
	public void Increment()
	{
		count++;
	}
}

class Mythread extends Thread
{
	Counter count;
	
	public Mythread(Counter count)
	{
		this.count=count;
		
	}
	
	public void run()
	{
		for(int i=1;i<1000;i++)
		{
			count.Increment();
		}
	}
	
	
}

        class Mythread2 extends Thread
        {
        	
        	Counter count;
        	public Mythread2(Counter count)
        	{
        		this.count=count;
        		count.Increment();
        	}
        	
	
        }
