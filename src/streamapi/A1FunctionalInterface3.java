package streamapi;

import java.util.function.Supplier;

public class A1FunctionalInterface3 {

	public static void main(String[] args) {
	
		Supplier<String> sup = () -> {
			
			int result =  (int) (Math.random()*90000+10000);
			
			return String.valueOf(result);
		};
		
		
		System.out.println(sup.get());

	}

}
