package java_codes.Hashcode;

class  Anuuuu
{
	int id;
	String name;
	
	public Anuuuu(int id, String name )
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

public class ContractOfEquals {

	public static void main(String[] args) {
		Anand an = new Anand(1,"Anuradha");    // null
		Anand an2 = new Anand(1,"Anuradha");
		Anand an3 = new Anand(1,"Anuradha");
		
		System.out.println(an.equals(an2) && an2.equals(an3));
		
		//1) reflexive property
		// call itself is always true in .equals but not null values
		
		System.out.println(an.equals(an));
		// System.out.println(an.equals(null));  always falsee
		
		//2) Symmentry property
		  
		// x=y => true then y=x=> true
		
		System.out.println(an.equals(an2));    // true
		System.out.println(an2.equals(an));    //true

		
		// 3)transitive
		
		// if x=y=z => true then x=z => true
		
		System.out.println(an.equals(an2) && an2.equals(an3) && an.equals(an3));
		System.out.println(an.equals(an3));
		
		
		// 4)Consistance
		
		// if first time run o/p is true then you have to run multiple time o/p remains true in .equals
		// if you have t changes value at that time only changes the o/p
		
		System.out.println(an.equals(an2));
		
		
		//5) NOTNULL
		
		// .Equals Null always false 
		
		//   System.out.println(an.equals(null));
	}

}
