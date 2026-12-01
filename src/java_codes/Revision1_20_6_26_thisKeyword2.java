package java_codes;

//Constructor Chaining//jumping Statement this()

class MHStands {
	
	public MHStands()
	{
		this(1);
		System.out.println("heyyy this the stand of mahrashtra Indapur");
	}
	
	public MHStands(int i)
	{
		this(1,2);
		System.out.println("this is also the stand of an maharashtra Pune");
	}
	
	public MHStands(int i,int j)
	{
		this("aj");
		System.out.println("this is also the stand of the maharashtra Akluj");
	}
	
	public MHStands(String s)
	{
		System.out.println("this is also stand of the maharashtra Latur");
	}
	
}

public class Revision1_20_6_26_thisKeyword2 {

	public static void main(String[] args) {
		
		MHStands MH = new MHStands();
		

	}

}
