package java_codes.InterfaceFunctional_Rev;

import java.util.function.Consumer;

class Raja implements Consumer<String>
{
	public void accept(String s)
	{
		System.out.println(s);
		
	}
}

public class Cosumer {

	public static void main(String[] args) {
		
	Raja m1 = new Raja();
	m1.accept("ananda");   //without using the lamda
	
	
	Consumer<Integer> ad =  ((s) -> {System.out.println(s*2);});
                ad.accept(2);
                
    Consumer<Integer> ad1 = ((t) -> {System.out.println(t*8);});
    
    Consumer<Integer> ad2 = ad.andThen(ad1);
    ad2.accept(100);
    
    
	}

}
