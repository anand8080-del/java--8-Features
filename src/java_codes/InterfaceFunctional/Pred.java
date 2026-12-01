package java_codes.InterfaceFunctional;

import java.util.function.Predicate;


//class Demo implements Predicate<Integer>
//{
//	public boolean test(Integer t)
//	{
//		return t>10;
//		
//	}
//}

public class Pred {

	public static void main(String[] args) {
		
Predicate<Integer> xx = (t) -> {return t<5;};
		
		System.out.println(xx.test(4));

	}

}
