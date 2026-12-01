package multithreading;  //OBJECT LEVEL SYNCHRONIZATION 1)METHOD LEVEL SYNCHRONIZATION *********
                                                       //2) BODY LEVEL SYNCHRONIZATION

class Table
{
	public synchronized void printTable(int num)
	{
		for(int i=1;i<=10;i++)
		{
			System.out.println(i*num);
			
			try 
			{
				Thread.sleep(2000);
			}
			catch(InterruptedException ee)
			{
				ee.printStackTrace();
			}
		}
		
		
	}
	
}

class myThread extends Thread
{
	
	Table t;
	
	public myThread(Table t)
	{
		this.t=t;
	}
	
	public void run()
	{
		t.printTable(999);
	}
		
}

class myThread2 extends Thread
{
	Table t1;
	
	public myThread2(Table t1)
	{
		this.t1=t1;
	}
	
	public void run()
	{
		t1.printTable(555);
	}
}

public class Threads5 {
	
	public static void main(String[] args) {
		
		Table tt = new Table();
		
		myThread s1= new myThread(tt);
		myThread2 s2 = new myThread2(tt);
		
		s1.start();
		s2.start();
		
		
		
	}

}
