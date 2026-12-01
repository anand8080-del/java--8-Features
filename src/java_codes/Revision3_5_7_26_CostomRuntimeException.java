package java_codes;  //Costome Runtime Exception// 
                     //uncheacked Exception //
//this Exception are occured after the program RUN .... but in case you have to know Exception Occured that time handles is good thing 
// for example 10/0 infinity its gives Exception at runtime but you can handle it is the good thing
// for Example ATM pin must be 4 digit

class AtmPinException extends RuntimeException
{
	public AtmPinException(String message)
	{
		super("Its occured at Runtime After the Entering pin.......");
		System.out.println(message);
	}
}

class Pin
{
	int pinid;
	
	public Pin(int pinid)
	{
		this.pinid=pinid;
	}
	
	public void runtimehandler()
	{
		try {
			
			if(pinid>0 && pinid<5)
			{
			    System.out.println("okay!!!!!!!!!!!!");
			}
			else {
				
				throw new AtmPinException("please write correct pin reeeeeeee ");
			}
		}
		catch(AtmPinException ee)
		{
			System.out.println("Exception "+ee);
			System.out.println(ee.getMessage());
		}
		finally {
			
			System.out.println("I am Execute Each and Every time whether exception occured or not ");
			System.out.println("only jvm crash that time finally not Execute");
		}
	}
}



public class Revision3_5_7_26_CostomRuntimeException {

	public static void main(String[] args) {
		
          Pin p1 = new Pin(1234);
          p1.runtimehandler();
	}

}
