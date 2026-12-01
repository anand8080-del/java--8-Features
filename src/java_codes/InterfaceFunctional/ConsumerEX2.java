package java_codes.InterfaceFunctional;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

class Nanda implements Consumer<Integer>
{

	@Override
	public void accept(Integer t) {
		
		List<Integer> xx = new ArrayList<>();
		xx.add(10);
		xx.add(20);
		xx.add(30);    //[10,20,30] => 60
		
		List<Integer> xx1 = Arrays.asList(1,2,3,4,5);
		
		List<List<Integer>> xx2 = new ArrayList<List<Integer>>();
		//[  []  ,  []   ]   2d List
		
		System.out.println(xx2);
		
		
		
//		int sum=0;
//		for(int i : xx)
//		{
//			sum+=i;
//			
//		}
//		System.out.println(sum);
		
		for(List<Integer> yy : xx2)
		{
			Nanda  a1 = new Nanda();
			a1.accept(1);
		}
		
		
	}
	
}


public class ConsumerEX2 {

	public static void main(String[] args) {
		
		Nanda  a1 = new Nanda();
		a1.accept(1);
		
		

	}

}
