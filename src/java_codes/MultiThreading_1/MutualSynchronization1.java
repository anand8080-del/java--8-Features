package java_codes.MultiThreading_1;

import java.util.ArrayList;
import java.util.List;

class Simple
{
	List<Integer> list1 = new ArrayList<Integer>();
	int num=1;
	
	synchronized public void add() throws InterruptedException
	{
		if(list1.size()==10)
		{
			System.out.println("MEMORY FULL ");
			wait();
		}
		else
		{
			list1.add(num);
			System.out.println("ADDED NUM : "+num);
			notify();
			num++;
		}
	}
	
	synchronized public void remove() throws InterruptedException
	{
		if(list1.size()==0)
		{
			System.out.println("NO SUCH ELEMENT IN LIST");
			wait();
		}
		else
		{
			int res =list1.remove(0);
			System.out.println("REMOVED : "+res);
			notify();
		}
	}
}

class Producer22 extends Thread
{
	Simple sam;
	
	public Producer22(Simple sam)
	{
		this.sam=sam;
		
	}
	
	public void run()
	{
		while(true)
			{
		try
		{
			sam.add();
			Thread.sleep(1000);
		}
		catch(InterruptedException ee)
		{
			ee.printStackTrace();
		}
			}
		
	}
}

class Consumer22 extends Thread
{
	Simple sam1;
	
	public Consumer22(Simple sam1)
	{
		this.sam1=sam1;
	}
	
	public void run()
	{
		while(true)
		{
			try {
				sam1.remove();
				Thread.sleep(2000);
			}
			catch(InterruptedException ee)
			{
				ee.printStackTrace();
			}
				
			}
		}
	}






public class MutualSynchronization1 {

	public static void main(String[] args) {
		
		Simple S1 = new Simple();
		
		Producer22 P1 = new Producer22(S1);
		
		Consumer22 C1 = new Consumer22(S1);
		
		P1.start();
		C1.start();
		

	}

}
