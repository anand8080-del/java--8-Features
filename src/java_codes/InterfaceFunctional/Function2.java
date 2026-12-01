package java_codes.InterfaceFunctional;

import java.util.function.Function;

public class Function2 {

	public static void main(String[] args) {
		
		Function<String,Integer> fun = (i) -> {
			
			System.out.println("heyy this is a tree ");
			
			return i.length();
				
		};
		
		Function<Character[] , String> fun2 = (c) -> {
			
			System.out.println(" the name is yash");
			
			String s = new String();
			for( char c1 : c)
			{
				s+=c;
			}
			
			return s;
		};

	}

}
