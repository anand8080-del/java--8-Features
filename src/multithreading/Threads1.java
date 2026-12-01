package multithreading;

class MyThread extends Thread
{
	public void run()
	{
		System.out.println("start the running thread after callling");
	}
}

public class Threads1 {

	public static void main(String[] args) throws InterruptedException{

		MyThread mth = new MyThread();
		mth.start();
		Thread.sleep(9000);
	}

}
