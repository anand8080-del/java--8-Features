package java_codes.oops2;
// CHEACKED/HANDELED/COMPILETIME EXCEPTION

public class Finally {

	public static void main(String[] args) {
		int [] num= {1,2,3,4};
		//ArrayIndexOutOfBoundsException ex = new ArrayIndexOutOfBoundsException();
		
		try
		{
			System.out.println(num[5]);
		}
		catch(ArrayIndexOutOfBoundsException ex)
		
		{
			System.out.println("	THIS CODE NOT BE A RUN BECOUSE ARRAY INDEX IS OUT OF  BOUND "+ex);
		}
		
		finally
		{
			System.out.println("..........THE END.........");
		}
	}

}
