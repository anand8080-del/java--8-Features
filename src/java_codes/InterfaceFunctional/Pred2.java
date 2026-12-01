package java_codes.InterfaceFunctional;

import java.util.function.Predicate;

public class Pred2 {

	public static void main(String[] args) {
		
//		Predicate<Integer> obj = (i) -> {return i%2==0;};
//		
//		System.out.println(obj.test(100));
//		
		//palindrome using a predicate
		
		Predicate<String> a1 = (i) -> {
			
			StringBuffer sb = new StringBuffer(i);
			String s = sb.reverse().toString();
			
			return i.equals(s);
		};
		
		Predicate<String> a2 = (j) -> {return j.length()>4;};
		
		Predicate<String> a3 = a1.and(a2);
		
		System.out.println(a3.test("madam"));
		
	
	}

}
