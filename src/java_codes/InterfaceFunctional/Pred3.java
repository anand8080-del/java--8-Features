package java_codes.InterfaceFunctional;

import java.util.function.Predicate;

public class Pred3 {

	public static void main(String[] args) {
		
		// AND METHOD IN PREDICATOR
		
//		Predicate<String> xx = (s) -> {
//			
//			StringBuffer xy = new StringBuffer(s);
//			
//			String xyy = xy.reverse().toString();
//			
//			return s.equals(xyy);
//			
//		};
//		
//		Predicate<String> p2 = (i) -> {return i.length()>4;};
//		
//		Predicate<String> p3 = xx.and(p2);
//         System.out.println(p3.test("madam"));
		
		
		//OR METHOD IN PREDICATOR
		
//		Predicate<Integer> p4 = (x) -> {return x%2==0;};
//		
//		Predicate<Integer> p5 = (y) -> {return y>=18;};
//		
//		Predicate<Integer> p6 = p4.or(p5);
//		
//		System.out.println(p6.test(50));
//		
		
		// NEGATE METHOD IN PREDICATE
		
       Predicate<Integer> p4 = (x) -> {return x%2==0;};
	
		Predicate<Integer> p5 = (y) -> {return y>=18;};	
		Predicate<Integer> p6 = p4.or(p5).negate();
		
	     System.out.println(p6.test(50));
		
		
	//	.negate used to inverse the given o/p  wich having two conditions and NOT method having a single condition
		
		
		

	
	}

}
