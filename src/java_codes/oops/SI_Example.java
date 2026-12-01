package java_codes.oops;

class Std
{
	String name;
	int id;
	String state;
	
	public void Setvalues(String name, int id)
	{
		this.name=name;  //no compulsion to how many values are assigned
		this.id=id;
		
	}
	
	public String getname()
	{
		return this.name;
		
	}
	public int getid()
	{
		return this.id;
		
	}
	
	
}

public class SI_Example {

	public static void main(String[] args) {
		
		Std stn = new Std();
		stn.name="anuradha";
		stn.id=123;
		
		String result = stn.getname();
		int result1= stn.getid();
		System.out.println(result );
		System.out.println(result1);
		
	}

}
