package java_codes;
                   //Encapsulation//
class Account
{
	private String AccountHolder;
	private double  balance;

public void setAccountHolder(String AccountHolder)
{
	this.AccountHolder=AccountHolder;
}
public void setBalance(int  balance)
{
	this.balance=balance;
}

public String getName()
{
	return this.AccountHolder;
}

public double getAmount() 
{
	return this.balance;
}

public void deposit(double amount)
{
	balance=balance+amount;
	System.out.println("your entered Amount is "+amount);
	System.out.println("your total balance now is...."+balance);
}

public void withdraw(double amount)
{
	if(balance>0)
	{
		balance= balance-amount;
		System.out.println("your withdraw Amount "+amount);
		System.out.println("your total Amount is now"+balance);
	}
	else
	{
		System.out.println("invalid");
	}
}
}
public class Revision2_2_7_26_Opps4 {

	public static void main(String[] args) {
		
		Account Ac = new Account();
		Ac.setAccountHolder("Anand");
		Ac.setBalance(10000);
		
		System.out.println(Ac.getName());
		System.out.println(Ac.getAmount());
		
		Ac.deposit(2000);
	    Ac.withdraw(5000);
	}

}
