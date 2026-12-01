package java_codes.oops3;

class par
{
	public par getobject()
	 {
		 System.out.println("its parent object");
		 return new  par();
		 
		 
	 }
}
  class Chil extends par
  {
	   public  Chil getobject()
	   {
		   System.out.println("its child object");
		   return new Chil();
		   
	   }
  }

public class Example2 {

	public static void main(String[] args) {
		
		
		Chil xx = new Chil();
		xx.getobject();
	
		     
		
		 
	}

}
