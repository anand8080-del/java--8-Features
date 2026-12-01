package java_codes.Hashcode;

import java.util.Objects;
// for .equals() true and same hashcode both overriding is most imporatant(.equals() & the Hascode())
class Annnn 
{
	int id;
	String name;
	
	public Annnn(int id , String name)
	{
		this.id=id;
		this.name=name;
	}
	
	public boolean equals(Object obj)
	{
		Annnn an = (Annnn)obj;
		return this.id==an.id && this.name.equals(an.name);
	}
	
	public int hashCode()
	{
		return Objects.hash(id, name);
		
		
	}
}

public class HashcodeAndEquals {

	public static void main(String[] args) {
		
           Annnn an1 = new Annnn(1,"anand");
           Annnn an2 = new Annnn(1,"anand");
           System.out.println(an1.equals(an2));
           System.out.println(an1.hashCode());
           System.out.println(an2.hashCode());
           
	}
}
