package streamapi;

import java.util.function.Predicate;

public class A2FunctionalInterface1 {

	public static void main(String[] args) {
		
		Predicate<String> str = (s) -> 
		{
			StringBuffer sb = new StringBuffer(s);
			
			String s1 =sb.reverse().toString();
			
			return s.equals(s1);
		};
		
		System.out.println(str.test("appa"));
		
//		System.out.println(str.test("madam"));
//		
//		System.out.println(str.test("ann"));
		
		Predicate<String> itr = (i) -> {
			
			return i.length()>5;
		};
		
		
//	Predicate<String> p3 =	str.and(itr);
		
       Predicate<String> p3  = str.or(itr.negate());  // its true OR operation but becouse of this negate its fallse

	System.out.println(p3.test("Ananda"));
	
	
	
	Predicate<String> p = Predicate.isEqual(str);
	
	   System.out.println(p.test("appa"));
	   
	   
	   Predicate<Integer> pred34 = Predicate.not((i) -> {
		   
		   return i>2;
	   }); 
	   
	              System.out.println(pred34.test(-1));
	
                  
		

	}

}
