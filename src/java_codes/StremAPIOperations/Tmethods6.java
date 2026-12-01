package java_codes.StremAPIOperations;

import java.util.function.BiFunction;
import java.util.function.Function;

public class Tmethods6 {

	public static void main(String[] args) {
		
//		BiFunction<String , String[],Integer> bi = (s,s1) -> {return s.length()+s1.length;};
//		
//		System.out.println(bi.apply("abcd", new String[] {"abcd","efgh","ijkl","SJBS"}));
//		
//			BiFunction<String , Integer , String> 
//			ab1= (str , times) -> {return str.repeat(times);};
//			
//			System.out.println(ab1.apply("hiiii ", 2));
		
		// andThen() method in BiFunction
		
		BiFunction<String , String , Integer> ab1 = 
				(s1,s2) -> {return s1.length()+s2.length();};
				
				
				
		Function<Integer, String> ab2 =
				(s3) -> {return s3.toString();};
				
				BiFunction<String , String , String > ab4 = ab1.andThen(ab2);
				
				System.out.println(ab4.apply("anand ", "Anuradha"));
				
				
		
			
			
			

	}

}
