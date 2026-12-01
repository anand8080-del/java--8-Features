package java_codes;

import java.util.Scanner;

public class Revision_15_5_26_Switch_Statement {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a day in small letters");
		String day=sc.next();
		switch(day)
		{
		case "monday":
		{
			System.out.println("heyy today is monday");
			break;
			
		}
		
		case "tuesday":
		{
			System.out.println("heyy today is tuesday");
			break;
		}
		
		case "wednseday":
		{
			System.out.println("heyy today is wednseday");
		     break;
		}
		
		case "thursday":
		{
			System.out.println("heyy today is thursday");
			break;
		}
		
		case "friday":
		{
			System.out.println("heyy today is friday");
			break;
			
		}
		
		case "saturday":
		{
			System.out.println("heyy today is saturday");
			break;
			
		}
		
		case "sunday":
		{
			System.out.println("heyy today is sunday");
			break;
			
		}
		
		default :
		{
			System.out.println("invalid input");
			
		}
		     
		}

	}

}
