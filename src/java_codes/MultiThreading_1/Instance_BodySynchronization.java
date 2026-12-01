package java_codes.MultiThreading_1;



class Studentr
{
	int roll=0;
	
	
	int roll1=0;
	
	public void increment()
	{
		synchronized (this){
		this.roll++;
		}
		
		this.roll1++;
		
	}
	
	public int getvalue()
	{
		return this.roll;
	}
	
	public int getvalue1()
	{
		return this.roll1;
	}
	
}

class Anans extends Thread
{
	Studentr Student;
	Anans(Studentr Student)
     {
	this.Student=Student;
     }
	
	public void run()
	{
			for(int i=0;i<=1000;i++)
			{
				Student.increment();
			}
	}

}

public class Instance_BodySynchronization {

	public static void main(String[] args) throws InterruptedException {
		
		Studentr xx1 = new Studentr();
		
		Anans one = new Anans(xx1);
		
		Anans two = new Anans(xx1);
		
		one.start();
		two.start();
		
		Thread.sleep(2000);
		
		System.out.println(xx1.getvalue());
		System.out.println(xx1.getvalue1());
		
		

	}

}
