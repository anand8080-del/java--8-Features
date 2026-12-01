package java_codes.StremAPIOperations;

import java.io.Closeable;
import java.io.IOException;
import java.util.Scanner;


public class Tmethods92 {

	public static void main(String[] args) {
		
		try(Scanner sc = new Scanner(System.in);)
		{
			int s = sc.nextInt();
			System.out.println(s);
			
		}
		
		catch(Exception ee)
		{
		    ee.printStackTrace();
		}

	}

}
