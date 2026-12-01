package java_codes.InterfaceFunctional_Rev;

import java.util.function.Predicate;



class Rev1 implements Predicate<String>
{
	public boolean test(String S) {
	
		return S.length()>4;
	}
	
	
}

public class Predicate1 {

	public static void main(String[] args) {
		
		Rev1 ccc = new Rev1();
		ccc.test("anand");   //  without lamda
		
		Predicate<String> pred= ((i) -> {return ccc.test("anand");});
		
//		System.out.println(pred.test("anand"));
		
		
		Predicate<Integer> pred1 = ((i) -> {return i>10;});
		
//		System.out.println(pred1.test(19));
		
		Predicate<Integer> pred2 =((i) -> {return i>45;});
		
		Predicate<Integer> pred3 =  pred1.and(pred2);
		Predicate<Integer> pred4 =  pred1.or(pred2);   //these threee are default methods in predicate<t>
		Predicate<Integer> pred5 = pred3.negate();
		
		//System.out.println(pred3.test(11));
		//System.out.println(pred4.test(11));
		
		
		Predicate<String> pred6 = Predicate.not((s) -> {return s.length()>5;});	
		Predicate<String> pred7 = Predicate.isEqual(pred6);
		
		System.out.println(pred6.test("Anandaaa"));    // both not and isEqual are static methods 
		System.out.println(pred7.test("ananda"));
		
		
	}

}
