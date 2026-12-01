package java_codes.oops2;

public class Exxception_handling {

	public static void main(String[] args) {
		int n=10;
		int m=0;
						
		try
		{
			int ans = n/m;
			System.out.println("Answer is "+ ans );
		}
		catch(ArithmeticException ex)

		{
			System.out.println("its not divisible by 0.....!");
		}
	}

}

