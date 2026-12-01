package java_codes.Hashcode;

import java.util.Objects;
// import java.util.Objects is in first

// in hashcode overriding provide both veriables to the return type then true you have to provide single then its fallse 
// but the both time hashcode same generated

class ST
{
	int num;
	String name;
	public ST(int num , String name)
	{
		this.num=num;
		this.name=name;
		
	}
	
	public int hashcode()
	{
		return Objects.hash(num);
		
	}
	
	
}

public class HashcodeAndEquals2 {

	public static void main(String[] args) {
		
     ST  anan = new ST(1,"ANAND");
     ST  anan1 = new ST(1,"ANAND");
     
     System.out.println(anan.equals(anan1));
     System.out.println(anan.hashcode());
     System.out.println(anan1.hashcode());
	}
}
