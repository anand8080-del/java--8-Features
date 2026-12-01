package java_codes.oops4;

class Account
{
	
	private String AccountHolder;
	private double balance;
	
	public void setAccountHolder(String AccountHolder)
	{
		this.AccountHolder=AccountHolder;
	}
	
	public String gateAccountholder()
	{
		System.out.println(" AccountHolder name is: "+AccountHolder);
		return AccountHolder;
	}
	
	public void setbalance(int balance)
	{
		System.out.println("your available balance is "+balance + "Rs");
		this.balance=balance;
	}
	
	public double gatebalance()
	{
		return balance;
	}
	
	public void deposit(double amount)
	{
		if(amount>0)
		{
			 balance = balance + amount;
			 System.out.println("you deposited amount is "+10000 + "Rs");
			 System.out.println("your total amount is "+balance + "Rs");
			 
		}
	}
	
	public void withdraw(double amount)
	{
		balance = balance - amount;
		System.out.println("you withdraw amount is "+ amount +"RS");
		System.out.println("your total amount is "+balance + "Rs");
	}
	
	 
	
	
}

public class Example3 {

	public static void main(String[] args) {
		
		Account xx = new Account();
		
	     xx.setAccountHolder("Mrs: anand jagtap");	
		xx.gateAccountholder();
		xx.setbalance(2000);
		xx.gatebalance();
		
		xx.deposit(10000);
		xx.withdraw(500);
		
		xx.gatebalance();
		
		
		
		
		
		

	}

}
