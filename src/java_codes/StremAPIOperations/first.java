package java_codes.StremAPIOperations;

import java.util.List;
import java.util.function.Consumer;

public class first {

	public static void main(String[] args) {
		
		List<Integer> list1 = List.of(10,20,30,40,50,60,70,80,90,100);
//		Anand xx = new Anand();
		list1.stream().forEach((i) -> {System.out.println(i*2);});
		
		
	}

}

//class Anand implements Consumer<Integer>
//{
//
//	@Override
//	public void accept(Integer t) {
//		System.out.println(t*2);
//		
//	}
//	
//}
