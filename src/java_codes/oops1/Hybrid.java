package java_codes.oops1;
// these is the hybrid inheritance becouse the multilevel inheritance and hierarchical inheritance both used in single code 
// the combination of one or more inheritance is colled hybrid inhritance.


class Huindai
{
}
	class Creata extends Huindai
	{
	    void creata()
	    {
	    	System.out.println("CREATA");
	    	System.out.println("4 airbags");
	    	System.out.println("Air suspension ");
	    	System.out.println("5 sitter");
	    }
	}

	
	class Mini_creata extends Creata
	{
		void mini_creata()
		
		{
			
			System.out.println("MINI_CREATA");
			System.out.println("also CREATA features and this more FEATURES added");
			System.out.println("extra LED headlights");
			System.out.println("more ground clearance ");
		}
	}
	
	
	class Verana extends Huindai
	{
		void verana()
		{
			
			System.out.println("**********VERANA********");
			System.out.println("add more safety features");
			System.out.println("big sunroof added ");
			System.out.println("engine placed front side");
			
		}
	}


public class Hybrid {

	public static void main(String[] args) {
		
      Mini_creata XX = new Mini_creata();
      Verana X = new Verana();
      XX.creata();
      XX.mini_creata();
       X.verana();
      
      
      
	}

}
