package java_codes.oops;

// EXAMPLE OF AN SETTER INJECTION
class Asss
{
	
	int roll;
	String name;
	char gender;
	
	public void setvalue(int roll, String name)
	{ 
		this.roll=roll;
		this.name=name;
	
	}
	public int gatee()
	{
		
		return 10;
	}
	
	public String gatter()
	{
		
		return "dnj";
	}
	
	
}


public class Revision {

	public static void main(String[] args) {
		
          Asss nn = new Asss();
          nn.gatee();
          nn.roll=22222;
          nn.gatter();
          nn.name="youuuuuuuuu";
          System.out.println(nn.gatee());
          System.out.println(nn.gatter());
	}

}
