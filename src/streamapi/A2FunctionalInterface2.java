package streamapi;

import java.util.function.Consumer;

public class A2FunctionalInterface2 {

	public static void main(String[] args) {
	
		Consumer<String> str = (s) -> {System.out.println(s.length());};

		str.accept("prasad");
		
		Consumer<String> itr = (i) -> {System.out.println(i.toUpperCase());};
		
		itr.accept("Prasad");
		
		 Consumer<String> res=  str.andThen(itr);
		 
		 System.out.println(res);
		
	}

}
