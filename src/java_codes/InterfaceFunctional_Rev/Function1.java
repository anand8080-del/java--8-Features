package java_codes.InterfaceFunctional_Rev;

import java.util.function.Function;

class ANAND implements Function<String,Integer>
 {
	 public Integer apply(String s)
	 {
		 return s.length();
	 }
 }

public class Function1 {

	public static void main(String[] args) {
	
		ANAND a1 = new ANAND();
		int a =a1.apply("anand");
		System.out.println(a);       // its without lambda
		
		System.out.println(a1.apply("maharashtra"));
		
		//using lambda
		
		Function<String , Integer> fun2 = ((i)->{return i.length(); });
		Integer fun4 = fun2.apply("anand");  //int also be a done
		System.out.println(fun4);
		
		
		System.out.println(fun2.apply("maharashtra"));
		
		
	}

}
