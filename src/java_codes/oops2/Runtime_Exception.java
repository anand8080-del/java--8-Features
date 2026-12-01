package java_codes.oops2;

//Runtime exception occured during program execute
// some mistakes occured in program that show you after the execution like 1/0



public class Runtime_Exception {

	public static void main(String[] args) {
		//1)ArithmaticException
		
		int a=1;
		int b=0;
		
	
		
		try {
			int Result = a/b;
			
			System.out.println(Result);
		}
		catch(ArithmeticException ee)
		{
			System.out.println("i am handle the runtime Exception with the help of try and catch");
		}
		
		
		
		// Runtime Exception is occured but with the help of try and catch you have to handle this Exception also
		
		
		

	}

}
