package java_codes.oops1;

               // inside the class yoou have to use method as well as constructor
class Parle
{
	public void happy()
	{
		System.out.println("**********first version of parle**********");
		System.out.println("Happy most famous in the maharashtra ");
	}
	public void marrie()
	{
		System.out.println("  marrie most famous in the karnataka ");
	}
	
}
      class Magix extends Parle
      {
    	     public void test()
    	     {
    	    	 System.out.println("***********its second version of parle***********");
    	    	 System.out.println("its magix very testy version of parle");
    	     }
    	     
  }
      
      class Crackjack extends Magix
      {
    	  public void use()
    	  {
    		  System.out.println("*********its third version of parle**********");
    		  System.out.println("the  crackjack product used for the suger free costomers");
    		  
    	  }
 }
// multilevel inheritance: if any class inheritance having parents and also child
      //Magix having parent and also child
public class Multilevel__ {

	public static void main(String[] args) {
		
    Crackjack A1 = new Crackjack();
    A1.happy();
    A1.marrie();
    A1.test();
    A1.use();
    
        
	}

}
