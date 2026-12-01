package java_codes.MultiThreading_1;

class AJJJ
{
	int i=0;
	int j=0;
	
	public void increase()
	{
		this.i++;
		
		this.j++;
		
	}
	
//	public void decrease()
//	{
//		this.i--;
//		this.j--;
//	}
	
	public int getval()
	{
		return this.i=i; 
		
	}
	
	public int getal1()
	{
		return this.j=j;
	}
}

class Anuu extends Thread
{
	AJJJ an;
	
	public Anuu(AJJJ an)
	{
		this.an=an;
	}
	
	public void run()
	{
		for(int i=0;i<1000;i++)
		{
			an.increase();
			
		}
	}
}

public class Instance_Synchronization11 {

	public static void main(String[] args) {
		
		AJJJ anand1 = new AJJJ();
		
		AJJJ anand2 = new AJJJ();
		
		Anuu one =  new Anuu(anand1);
		
		Anuu two = new Anuu(anand2);
		
		one.start();
         two.start();
         
         System.out.println(anand1.getal1());
         
         System.out.println(anand2.getval());
        

	}

}
