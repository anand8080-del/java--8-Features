package java_codes.loops;

class Anand {
	
	int roll;
	String name;
	
	public void Setvalues(String name,int roll)
	{
		this.name=name;
		this.roll=roll;
		
	}
	
	public  String Gatevalue()
	{
		return name;
	}
	public int Gateid()
	{
		return roll;
		
	}

	
	
}

public class Csetter_and_Gatter {

	public static void main(String[] args) {
		
         Anand anuu = new Anand();
         anuu.name="anand";
         anuu.roll=143;
         
         String result=anuu.Gatevalue();
         int  result2= anuu.Gateid();
         
         System.out.println(result);
         System.out.println(result2);
         
         
	}

}
