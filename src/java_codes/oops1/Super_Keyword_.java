package java_codes.oops1;

class Maruti
{
	
	public Maruti()
	{
		super();
		System.out.println("cost is vveryy less but not comfertable for the safety...!");
	}
	
}

class Suzuki extends Maruti
{
	public Suzuki()
	{
		super();
		System.out.println("it is a Sister branch of the maruti....!");
	}
	
}

class Grand_vitara extends Suzuki
{
	public Grand_vitara(String str)
	{
		super();
		System.out.println("the most famous car of the Maruti Suzukii.....!");
	}
}

public class Super_Keyword_ {

	public static void main(String[] args) {
		
		
         Grand_vitara XX = new Grand_vitara("str");
         
         
         
	}

}
