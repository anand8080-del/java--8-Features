package java_codes.MultiThreadingCodes;

class Laptop
{
	int ram=0;
     
	int rom=0;
	
	public void increase()
	{
		synchronized (this){ 
			
			this.ram++;         //Specific block synchronized , Most Important in RealWorld Programmig
		}
		
		this.rom++;
	}
	
	public int getSpace()
	{
		return ram;
	}
	
	public int getSpace1()
	{
		return rom;
	}
}

class MyThread1 extends Thread
{
	Laptop Lap;
	
	public MyThread1(Laptop Lap)
	{
		this.Lap=Lap;
	}
	
	public void run()
	{
		for(int i=0;i<100000;i++)
		{
			Lap.increase();
		}
	}
}

public class WWBlockLevelSynchronization {

	public static void main(String[] args) throws InterruptedException {
		
		Laptop LA = new Laptop();
		
		MyThread1 M1 = new MyThread1(LA);
		
		MyThread1 M2 = new MyThread1(LA);
		
		M1.start();
		
		M2.start();
		
	    Thread.sleep(2000);
		
		System.out.println(LA.getSpace());
		System.out.println(LA.getSpace1());
		

	}

}
