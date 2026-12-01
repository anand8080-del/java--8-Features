package java_codes.oops4;

class Person
{
   private int SocialId;
	private String Name;
	
	public Person(int Id, String Name)
	{
		this.Name=Name;
		this.SocialId= Id;
		
	}
	
	
	public String GateName()
	{
		System.out.println("welcome to my profile");
		return Name ;
		
		
	}
	
	private void SetName()
	{
		this.Name=Name;
		
	}
	
	public boolean ValidSocialId()
	{
		return SocialId > 0 && SocialId<2222;
		
		
		
		
	}
	
	
	
	
}

public class Encapsulation {

	public static void main(String[] args) {
	  
		
		Person xx = new Person(1001,"anandaa");
	            if(! xx.ValidSocialId())
	            {
	            	System.out.println("invalid Account**********PLEASE CHECK AGAIN");
	            }
	            else
	            {
	            System.out.println("Name:"+ xx.GateName());
	            }
	}

}
