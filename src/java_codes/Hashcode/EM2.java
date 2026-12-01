package java_codes.Hashcode;

class  Anand
{
	int id;
	String name;
	
	public Anand(int id, String name )
	{
		this.id=id;
		this.name= name;
	}
	
	public boolean equals(Object obj)
	{
		Anand a = (Anand)obj;  // Explicit casting 
		return this.id==id && this.name.equals(a.name);
	}
}

public class EM2 {

	public static void main(String[] args) {
		Anand an = new Anand(1,"Anuradha");
		Anand an2 = new Anand(1,"Anuradha");
		
		System.out.println(an.equals(an2));

	}

}
