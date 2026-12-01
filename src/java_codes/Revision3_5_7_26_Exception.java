package java_codes;  //Exception handling//



public class Revision3_5_7_26_Exception {

	public static void main(String[] args) {
		
		//Examples for handle java Exceptions
		
		int i=10;
		int j=0;
		
		try {            // you have to handle this type of Exceptions with the help of try and catch block
			             //if you have also handle this Exceptions like arrayIndexOutOfBound
			
			System.out.println(i/j);
		}
		catch(ArithmeticException ee)
		{
			System.out.println("Arithmatic Exception ...."+ee);
		}
		
		
		//2)ArrayIndexOutOfBoundException
		
		int [] arr= {10,20,30,10,40,50,60};
		
		try {
			System.out.println(arr[7]);
		}
		catch(ArrayIndexOutOfBoundsException ex) //line number 37 and thhis is same but here we can pass only the object refferance 
		{
			System.out.println("Araay Index is not present....."+ex);
		}
		
		//ArrayIndexOutOfBoundsException ex= new ArrayIndexOutOfBoundsException();  we can create the object of Exception and handle them

		// if you want to Create Costom Exceptions to use throw Keyword 
	}

}
