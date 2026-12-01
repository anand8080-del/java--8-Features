package streamapi;  // with lambda Expression // 

@FunctionalInterface    // which is give the nformation this is the Functional Interface
interface Message1 
{
	
	void show();
}




public class A1LamdaExppresin1 {

	public static void main(String[] args) {
	
       
		Message1 Ma = () -> {
			System.out.println("heyyy i am Lambda Expression");
			};
			
			Ma.show();
			
			
			/**
			 * () methods input parameter
			 * -> lamda seperator Symbol
			 * {}  method body
			 */
			
			//SOME PROGRAMS ON THE LAMBDA EXPRESSION
			
			
			
			
	}

}
