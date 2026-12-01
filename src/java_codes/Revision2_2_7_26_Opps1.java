package java_codes;
           // multilevel inheritance//
// its create chain// for example son inherits the properties of father and father inherits the properties of grandfather 



class Parle 
{
   public void info()
   {
	   System.out.println("the company developed by the Parle");
	   System.out.println("the Owner of this company is Vishwa Shastri");
	   System.out.println("the company's main branch in INDIA");
   }
}

class MagixBiscuit extends Parle 
{
	public void info2()
	{
		System.out.println("5 Biscuits price is 5 Rupees");
		System.out.println("10 biscuits price is 10 Rupees");
	}
}

class MagixPlus extends MagixBiscuit
{
	public void info3()
	{
		System.out.println(" MagixPlus Bicuits its very Creamy Biscuits");
	}
}


public class Revision2_2_7_26_Opps1 {

	public static void main(String[] args) {
		
         MagixPlus mx = new MagixPlus();
         mx.info();
         mx.info2();
         mx.info3();
	}

}
