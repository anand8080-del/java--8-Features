package java_codes.InterfaceFunctional;
import java.util.function.Predicate;
public class Pred4 {

	public static void main(String[] args) {
		
		// it is a Ststic method in predicator
//		
//		Predicate<Integer> p1 = (i) -> {return i%2==0;};
//		
//		Predicate<Integer> p2 = Predicate.not(p1);
//		
//		System.out.println(p2.test(10));
		
//		
		
		// .Equql METHOD 
		
		Predicate<String> obj = Predicate.isEqual("Anand");
		
		System.out.println(obj.test("Anand"));
		
		
		//it is used to check obj method or Test method Arguments Equal or not 
		

	}

}
