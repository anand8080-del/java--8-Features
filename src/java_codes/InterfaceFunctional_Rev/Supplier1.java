package java_codes.InterfaceFunctional_Rev;
import java.util.function.Supplier;

class Anand implements Supplier<Integer>
{
	public Integer get()
	{
		return 111+15;
	}
	
	
}

public class Supplier1 {

	public static void main(String[] args) {
		
		Anand cc = new Anand();
		System.out.println(cc.get()); // Supplier without lambda
		
		Supplier<Integer> sup = (() -> {return 10;});  // with the lambda
		System.out.println(sup.get());
		
		
		//Otp generate
		
		Supplier<String> sup1= (() ->{
			
			int otp = (int) (Math.random()*50000+500000);
			
			return otp+"";
		});
		
		System.out.println(sup1.get());
		

	}

}
