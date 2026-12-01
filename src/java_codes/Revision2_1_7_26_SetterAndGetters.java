package java_codes;

import java.time.LocalDateTime;

class Salary
{
	private String name;
	private double Amount;
	private double pf;
	private LocalDateTime date; 
	
	public Salary()
	{
		this.name="Anand";
		this.Amount=37000;
	}

    public void setName(String name)
    {
    	   this.name=name;
    }
    
    public String getName()
    {
    	  return this.name;
    }
    
    public void setAmount(double Amount)
    {
    	   this.Amount=Amount;
    }
    public double getAmount()
    {
    	   return this.Amount;
    }
    
}

public class Revision2_1_7_26_SetterAndGetters {

	public static void main(String[] args) {
		
		Salary sal = new Salary();
//its possible to changes the data but in case you want to cant change anyone your data so make variables as a private 
		
         System.out.println(sal.getAmount());
         
		
	}

}
