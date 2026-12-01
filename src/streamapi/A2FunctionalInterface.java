package streamapi;

import java.util.function.Predicate;

class Demo implements Predicate<Integer>
{

	public boolean test(Integer t)
	{
		return t>0;
	}
	
}

public class A2FunctionalInterface {

	public static void main(String[] args) {
	
		Demo D = new Demo();
		boolean result =D.test(-10);
		
		System.out.println(result);
		
		System.out.println("========================================================");
		
		Predicate<Integer> pred = (i) -> {   // this is also the dynamic method dispatch at compile time take the refferance from the parent class and runtime create the object of child class that means Ananomus class this Switching is known as Dynamic method Dispatch
			
			return i>=0;   // with the help of lamda we can provide the implementation to test mehtod 
		};
		
		System.out.println(pred.test(-10));
	}

}
