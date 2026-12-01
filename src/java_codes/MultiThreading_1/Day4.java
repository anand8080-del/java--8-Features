package java_codes.MultiThreading_1;
                                   //Rcae condition in MultiThreading

public class Day4 {
	                        

	public static void main(String[] args) throws InterruptedException {
		
		Counter_Demo ddl = new Counter_Demo();
		
		
		One on = new One(ddl);
		Two toe = new Two(ddl);
		
		on.start();
		toe.start();
		Thread.sleep(2000);
		System.out.println(ddl.getvalue(ddl.num));
		
		
		
		
		
		
		
		
		
		
		
		

	}

}

class Counter_Demo
{
	int num=0;
	
	public void Increase()
	{
		this.num++;
		
	}
	
	public int getvalue(int i)
	{
		return this.num;
	}
}

class One extends Thread
{
	Counter_Demo demo;

	public One(Counter_Demo ddl) {
		
	}

	public void run()
	{
		for(int i=0;i<=1000;i++)
		{
			demo.Increase();
		}
	}
}

class Two extends Thread
{
	 Counter_Demo demo;
	 
	 public Two(Counter_Demo ddl) {
		
	}

	 public void run()
	 {
	
	for(int i=0;i<1000;i++)
	{
		demo.Increase();
	}
}
}


