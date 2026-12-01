package multithreading;

import java.util.Scanner;

class Animal22 implements Runnable
{
	public void run()
	{
		System.out.println("Enter the number");
		Scanner sc = new Scanner(System.in);
		double num= sc.nextDouble();
		
		for(int i=1;i<=10;i++)
		{
			System.out.println(num*2);
		}
		
		try {
			
			Thread.sleep(5000);
		}
		catch (InterruptedException e) 
		{
			e.printStackTrace();
		}
	}
}

public class Threads3 {

	public static void main(String[] args) throws InterruptedException {
		
		Animal22 xx = new Animal22();
		
		Thread s1 = new Thread(xx);
		Thread s2 = new Thread(xx);
		
		Thread.sleep(5000);
		
		s1.start();
		s1.join();
		s2.start();
	}

}
