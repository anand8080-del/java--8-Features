package java_codes;


class SIM1
{
	String company;
	
	public SIM1(String company)
	{
		this.company=company;
	}
	
	public void showSIM1()
	{
		System.out.println("SIM1 "+ company);
	}
}

class SIM2
{
	String company;
	
		public SIM2(String company)
		{
			this.company=company;
		}
		
		public void showSIM2()
		{
			System.out.println("SIM2 "+ company);
		}

	}

class Mobile
{
	SIM1 card1;
	SIM2 card2;
	
	public Mobile(SIM1 card1 , SIM2 card2)   //sim1 and sim2 are the classes and card1 and card2 are the objects.
	{                                        //apply compulsation to provide two objects as a parameter at that time creating object of the mobile 
		this.card1=card1;                    // this is CI constructor injecton
		this.card2=card2;
	}
	
	public void showMobile()
	{
		System.out.println("Mobile Started......");
		card1.showSIM1();
		card2.showSIM2();
	}
}

public class Revision1_20_6_26_thisKeyword3 {

	public static void main(String[] args) {
		
		SIM1 company1 = new SIM1("JIO");
		SIM2 company2 = new SIM2("IDEA");
		
		
		Mobile cards = new Mobile(company1,company2);   // as per rule of CI apply here to objects.
		
		cards.showMobile();

	}

}
