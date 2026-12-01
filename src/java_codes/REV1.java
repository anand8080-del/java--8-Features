package java_codes;

import java.util.Scanner;

public class REV1 {

	public static void main(String[] args) {
Scanner sc1 = new Scanner(System.in);
		System.out.println("ENTER YOUR PAYMENT: ");
		double payment = sc1.nextDouble();
		
		if (payment>=50000 && payment<=60000) {
			
		     //5% GST
			double GST = payment * 0.05;
			 double amount = payment - GST;
			 double pf = amount-2000;
			 double total_amount = pf;
			 double total_cutting  = payment - total_amount;
			 System.out.println("total cutting of your GST and PF is: "+total_cutting);
			 System.out.println("creadited Salary is(inc.tax) "+total_amount);
			 
			 
		}
		
		else if (payment >60000 && payment<=80000)
		{
			double GST = payment * 0.10;
			double amount = payment-GST;
			double pf = amount-2000;
			double cutting_amount = payment - pf;
			double salary = pf;
			System.out.println("total cutting is GST and PF is: "+cutting_amount);
			System.out.println("your creadited salary is()inc.tax "+salary);
		}
		else if (payment > 80000 && payment<=100000) {
			double GST = payment * 0.20;
			double amount = payment-GST;
			double pf = amount-2000;
			double cutting_amount = payment-pf;
			double salary = pf;
			
			
		}
		
		else if (payment>100000 && payment <= 400000)
		{
			double GST = payment *0.35;
			double amount = payment-GST;
			
			double pf = amount - 2000;
			double total_amount = payment - pf;
			double salary = payment - total_amount;
			System.out.println(salary);
			//in these block use diffenrant logic for same work
		}
		else if(payment>400000)
		{

          double GST = payment * 0.50;
          double amount=payment-GST;
          double pf = amount - 2000;
          double salary=pf;
          double cutting_amount = payment-pf;
          System.out.println("your salary is (inc.GST)"+salary);
          System.out.println("total cutting is gst+ pf is:"+cutting_amount);
          
          
          
		}
		else {
			System.out.println("no any TAX required");
			
		}
		
		
		
		
		for(int i=0;i<=100;i++)
		{
			if(i%2==0)
			{
				System.out.println("the number is even: "+i);
			}
			else
			{
				System.out.println("the number is odd:"+i);
			}
		}
	}

}
