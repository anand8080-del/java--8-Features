package java_codes.oops2;
// its also example of an compile time error

public class Throw {

	public static void main(String[] args) {
		int age= 17;
		
		try
		{
			if(age>18)
			{
				System.out.println("its eligible for vote....!");
			}
			else
			{
			throw new ArithmeticException();
			}
			
		}
		catch(ArithmeticException ex)
		{
			System.out.println("its not a eligible for a vote...........!");
		}
		
		finally {
			System.out.println("*********THE END*******");
		}

	}

}
