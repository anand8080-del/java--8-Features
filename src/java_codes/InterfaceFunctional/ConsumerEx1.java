package java_codes.InterfaceFunctional;

import java.util.function.Consumer;

class Demo2 implements Consumer<Integer>
{
	public void accept(Integer  t)
	{
		// does not return anything onliy print or terminate 
		System.out.println(t);
	}

	

	

}
//In consumer not return Anything

public class ConsumerEx1 {

	public static void main(String[] args) {
		
	  Demo2 xx = new Demo2();
	  xx.accept(101);
	 // POLYMORPHIC OBJECT
	  
	  Consumer<Integer> xy = new Demo2();
	  xy.accept(202);
	  
	  Consumer<Integer> xz = (t) -> {System.out.println(2020);};
	  xz.accept(1);
	
	  System.out.println("+++++++++++++++++++++++++++++++++++++++++++++++++++++++++");
		
	  System.out.println(ConsumerEx1.class);

	}

}
