package java_codes.StremAPIOperations;

import java.io.Closeable;
import java.io.IOException;

// EXAMPLE OF AN AUTOCLOSABLE


class Demo22 implements AutoCloseable
{

	@Override
	public void close() throws Exception {
		
		System.out.println("resourse is closed");   
		
	}
	
	public void run()
	{
		System.out.println("Resourse is open");
	}
	
}

                     //EXAMPLE OF AN CLOSABLE

class File implements Closeable
{

	@Override
	public void close() throws IOException {
		System.out.println("FILE IS CLOSED PLEASE CHECK AFTER SOMETIME");
		
	}
	
	public void open()
	{
		System.out.println("heyy Start the reading file is open");
	}
	
}

public class Tmethods93 {

	public static void main(String[] args) {
		
		
		  
		try(Demo22 cc = new Demo22())
		{
			cc.run();
		}
		catch(Exception ee)
		{
			System.out.println(ee);
		}
		
		
		//FOR THE CLOSABLE INTEFACE
		
		try(File xy = new File())
		{
			xy.open();
			
		}
		catch(IOException ee)
		{
			//System.out.println(ee);
			
			ee.printStackTrace();
		}

	}

}
