package java_codes.oops4;
              //create and login the account

class Login
{
	private int OTP;
	private String UserName;
	final static String password="anand@564";
	
	
	public Login(int OTP,String User, String pass)
	{
	    this.OTP=OTP;
	    this.UserName=User;
	    
	     
	}
	
	public boolean gateOTP()
	{
		return  OTP > 0000 && OTP<=9999;
		
	}
	
     public String gateName()
     {
    	      return UserName;
    	       		  
     }
     
     
	
	
	
	
}

public class Example {

	public static void main(String[] args) {
		
		Login xx = new Login(2220,"anand","anand@4545");
		
		
		
		if(!xx.gateOTP())
		{
			System.out.println("********invalid OTP********");
		}
		else
		{
			System.out.println("WELCOME TO PROFILE ");
		}
		
		
		
		
		
		
		xx.gateName();
		xx.gateOTP();
		
		
	}

}
