package java_codes;

import java.util.function.Predicate;

//predicate

//
//
//public class FunctionalInterfaceREV {
//
//	public static void main(String[] args) {
//		
//		//Rev1 ccc = new Rev1();
//		
//		Predicate<String> pred= ((i) -> {return ccc.test("anand");});
//		
////		System.out.println(pred.test("anand"));
//		
//		
//		Predicate<Integer> pred1 = ((i) -> {return i>10;});
//		
////		System.out.println(pred1.test(19));
//		
//		Predicate<Integer> pred2 =((i) -> {return i>45;});
//		
//		Predicate<Integer> pred3 =  pred1.and(pred2);
//		Predicate<Integer> pred4 =  pred1.or(pred2);   //these threee are default methods in predicate<t>
//		Predicate<Integer> pred5 = pred3.negate();
//		
//		System.out.println(pred3.test(11));
//		System.out.println(pred4.test(11));
//		
//		
//		Predicate<String> pred6 = ((s) -> {return s.length()>5;});
//		
//		Predicate<String> pred7 = ((s) -> {return s.length()>22;});
//		
//		Predicate<String> pred8 = pred6.equals(pred7);
//		
//		System.out.println(pred8);
//		
//	}
//
//}
