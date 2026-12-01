package streamapi;

interface Iadd<T>
{
	String info(T t1 , T t2);
}


public class A1LamdaExppresin2 {   // THIS IS THE WHOLE PROCESS OF LAMBDA EXPRESSION

	public static void main(String[] args) {
		
//		Iadd<String> I1 = (a,b) -> {
//			
//			System.out.println(a.concat(b));
//		};
//		
//		I1.info("Anand", " Shivraj");
		
		
		
		Iadd<String> I2 = (a,b) -> (a.toUpperCase().concat(b.toUpperCase()));
			
		
		String result = I2.info("AnAnd ", "Shivaaa");
		
		System.out.println(result );
       
	}

}
