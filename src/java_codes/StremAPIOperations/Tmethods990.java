package java_codes.StremAPIOperations;

import java.util.function.Supplier;
import java.util.function.Function;

class Animal11
{
	public Animal11()
	{
		System.out.println("heyy this is the non parameterised Constructor");
	}
	
	
	public Animal11(String s)
	{
		System.out.println("heyy this is the parameterised constructor");
	}
}

public class Tmethods990 {

	public static void main(String[] args) {
		
		//first two is the simple way to create the lambda
		
		Supplier<Animal11> s = () -> (new Animal11());
		s.get();
		
		Function<String , Animal11> fun= (i) -> (new Animal11());
		fun.apply("dn");
		
		// create a lambda for a refferance of constructor
		
		Supplier<Animal11> s1 = Animal11::new;
		s1.get();
		Function<String , Animal11> fun1 = Animal11::new;
		fun1.apply("dn");
		
		

	}

}
