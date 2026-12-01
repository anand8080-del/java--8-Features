package java_codes.InterfaceFunctional;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.function.Supplier;

public class Supplier1 {

	public static void main(String[] args) {
		
		
		Supplier<String > a1 = () -> {return "hello world";};
		System.out.println(a1.get());
		
		
		Supplier<Date> DateSupplier = () -> {return new Date();};
		
		System.out.println(DateSupplier.get());
		
		
		Supplier<Integer> a2 = () -> {
			
			int i =(int) (Math.random()*60);
			return i;
		};
		
		System.out.println(a2.get());
		
		

	}

}
