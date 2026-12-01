package java_codes.oops;


class Caste
{
	int k;
	String name;
	String maharashtra;
	
	
	public  void Caste(String name)  //instance method parameter assigned
	{
		// value are sated in method 
		this.name=name;
		//this.k=k;
		//System.out.println(name);
		
		
		
	}
	
	public String getvalue()
	{
		return name;
	//	return k;   // because its type integer don't give getValue
		
		
		
	}
	
}

public class CSetter_Gatter_method {

	public static void main(String[] args) {
		
		Caste maratha= new Caste();
		maratha.name="96k";
		maratha.getvalue();
		System.out.println(maratha.getvalue());
		
		
		
	

	}

}
