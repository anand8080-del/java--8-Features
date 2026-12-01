	package java_codes;
	//CONSTRUCTOR OVERLOADING IN DETAILS 
	
	class College {
		
		String name;
		int age;
		double payment;
		
		
		public College(String name , int age)
		{
           this.name=name;
           this.age=age;        
		}
		
		public College(double payment)
		{
			this.payment=payment;
		}
		
		public void setName(String name , int age)
		{
			this.name=name;
			this.age=age;
		}
		
		
		public void setPeymaent(double payment)
		{
			this.payment=payment;
			
		}
		
		public String getName()
		{
			return name;
		}
		public int getAge()
		{
			return age;
		}
		public double getPayment()
		{
			return payment;
		}
	}

public class Revision1_19_6_26_constructor3 {

	public static void main(String[] args) {
		
		College c = new College("Arati",23);
		College c1 = new College(100000);
		
		System.out.println(c.getName());
		System.out.println(c.getAge());
		System.out.println(c1.getPayment());
	}

}
