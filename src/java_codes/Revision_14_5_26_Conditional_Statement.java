package java_codes;

import java.util.Scanner;

public class Revision_14_5_26_Conditional_Statement {
	public static void main(String args[])
	{
		//for(int i=0;i<1000;i++)
		{
			
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Payment Amount");
		double Amount=sc.nextDouble();
		
		if(Amount>999 && Amount<5000)
		{
			
			double discount = Amount*0.05;
			System.out.println("Your Discount Is  "+discount);
			double PayAmount = Amount-discount;
			System.out.println("Congrasts get 5% off pay this Amount " + PayAmount);
			
		}
		
		else if(Amount>4999)
		{
			double discount2 = Amount*0.10;
			System.out.println("Your Discount Is "+discount2);
			double payAmount2 = Amount - discount2;
			System.out.println("congrats get 10% off pay this Amount "+payAmount2);
			
		}
		
		else if(Amount>5000)
		{
			double discount3 = Amount*0.15;
			System.out.println("Your Discount Is "+discount3);
			double payAmount3 = Amount-discount3;
			System.out.println("congrats get 15% off pay this Amount "+payAmount3);
		}
		else
		{
			System.out.println("NO ANY DISCOUNT FOR THIS AMOUNT");
		}
		
		}
		
		
//		for(int i=0;i<20;i++)
//		{
//			if(i>10)
//			{
//				System.out.println("dbsdjhshjd");
//				continue;
//				
//			}
//			
//			else {
//				
//				System.out.println("___________________________");
//			}
//		}
	}

}
