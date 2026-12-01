package java_codes.jfc;

import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;

class Studentt
{
	int id;
	String name;
	
	public Studentt(int id,String name)
	{
		this.id=id;
		this.name= name;
	}
	
	public boolean equals(Object obj)
	{
		Studentt s = (Studentt) obj;
		return this.id == s.id && this.name.equals(s.name);
	}
	
	public int hashCode()
	{
		return id;
		
	}
	
	public String toString()
	{
		return this.id+" "+this.name;
	}
}

public class E_hashset1 {

	public static void main(String[] args) {
		
		//in costom classes compulsary to Override methods like .equals and hashCode and Also toString for the Printing
		Studentt s1 = new Studentt(1,"Anand");
		Studentt s2 = new Studentt(1,"Anand");
		Studentt s3 = new Studentt(2,"Radha");
		
		HashSet<Studentt> S = new HashSet<Studentt>();
		S.add(s1);
		S.add(s2);
		S.add(s3);
		
		System.out.println(S);
		
		

	}

}
