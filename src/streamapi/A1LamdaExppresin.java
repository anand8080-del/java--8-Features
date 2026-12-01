package streamapi;    // without lambda Expression //

interface Message 
{
	void info();   // bydefault its public Abstract method
}

//class Anand implements Message   //1) mplements from another class
//{
//	// you need to do this without Lamda to provide implementation to the interfaces
//	
//	public void info()
//	{
//		System.out.println("Hello Anand i am ,,,,");
//	}
//}

public class A1LamdaExppresin {

	public static void main(String[] args) {
		
		Message M = new Message() {   //2)inner ananomous class 
			
			public void info()
			{
				System.out.println("hello anand this message for you ");
			}
		};
		
          M.info();
	}

}
