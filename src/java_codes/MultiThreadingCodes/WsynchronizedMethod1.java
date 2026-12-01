package java_codes.MultiThreadingCodes;

class BankAcc
{
	 int balance=0;
	
	public synchronized void Increase()
	{
		this.balance++;
		
	}
	
	public int getbalance()
	{
		return balance;
	}
}

class MyThread extends Thread
{
	BankAcc Account;
	
	public MyThread(BankAcc Account)
	{
		this.Account=Account;
	}
	
	public void run()       //no need to create shared refferance becouse static methods calls with thier classname 
	{
		for(int i=0;i<100000;i++)
		{
		    Account.Increase();
		}
	}
}

public class WsynchronizedMethod1 {

	public static void main(String[] args) throws InterruptedException {
		
		BankAcc b1 = new BankAcc();
		
		MyThread m1 = new MyThread(b1);  // if constructor present that time its work only otherwise no
		
		MyThread m2 = new MyThread(b1);
		
		m1.start();
		
		m2.start();
		
		Thread.sleep(100);   //IMPORTANT OTHERWISE MAIN THREAD EXECUTE FIRST
		
		System.out.println(b1.getbalance());
		

	}

}
