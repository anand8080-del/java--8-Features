package java_codes.oops2;

import java.util.Scanner;

class InvalidIntegerException extends Exception
{
	public InvalidIntegerException(String str)
	{
		super("-**********better luck next time*********");
		System.out.println(str);
		
	}
}

public class CustomException1 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		int number = sc.nextInt();
		
		
        
        
        try
        {	
        	if(number>=1 && number<5)
        	{
        		System.out.println("this is eligible for PSI post");
        	}
        	else if(number>=4 && number<10)
        	{
        		System.out.println("this Student Eligible for the SI POST");
        	}
    	else if(number>= 9 && number<20)
        	{
        		System.out.println("this student Eligible for the CONSTABLE POST");
        	}
    	else
    	{
    		throw new InvalidIntegerException("this STUDENTS NOT BE HIRED BETTER LUCK FOR THE NEXT TIME ");
    		
    	}
        }
        	
        	catch(InvalidIntegerException ex)
        	{
        		System.out.println(ex.getMessage());
        	}
        	
        	finally
        	{
        		System.out.println("***********THE END*************");
        	}
        }
		
	}


