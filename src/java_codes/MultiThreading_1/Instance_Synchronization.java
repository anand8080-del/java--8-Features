package java_codes.MultiThreading_1;

class Anand
{
	int salary =0;
	
	int salary2 =0;
	
	public synchronized void increase()
	{
		
		this.salary++;
		
		this.salary2++;
		
	}
	

	public int getvalue()
	{
		return this.salary;
	}
	
	public int getvalue2()
	{
		return this.salary2;
	}
}

class ANNN extends Thread
{
	Anand Ananda;
	public ANNN(Anand Ananda)
	{
		this.Ananda=Ananda;
	}
	
	public void run()
	{
			for(int i=0;i<100000;i++)
			{
				Ananda.increase();
			}
	}
	

}


public class Instance_Synchronization {

	public static void main(String[] args) throws Exception{
		
		Anand An = new Anand();
		
		ANNN a1 = new ANNN(An);
		ANNN a2 = new ANNN(An);
		
		a1.start();
		a2.start();
		
		Thread.sleep(2000);
		
		System.out.println(An.getvalue());
		System.out.println(An.getvalue2());
		
		

	}

}
