package java_codes.MultiThreadingCodes;


class Anand 
{
	int salary=0;
	
	public void info()
	{
	   
		this.salary++;
		
	}
	
	public int getvalue()
	{
		return this.salary;
		
	}
}

class Anan extends Thread
{
	//Anand ad = new Anand();    //Anand ad is known as Shared refferance of object
	Anand ad;                    // and i have to create object in an nethod method , here used only refferance to call the method inside the thresd
	
	public Anan(Anand ad)
	{
		this.ad= ad;      
	}
	
	public void run()
	{
		for(int i=0;i<1000;i++)
		{
			ad.info();
		}
	}
	
}

public class WRaceCondition {

	public static void main(String[] args) throws InterruptedException {
		
		Anand ad = new Anand();
		
		Anan an = new Anan(ad);
		Anan an1 = new Anan(ad);
		
		an.start();
		an1.start();
		
		Thread.sleep(2000);
		
		System.out.println(ad.getvalue());
		
		

	}

}
