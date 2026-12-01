package java_codes.InterfaceFunctional;

import java.util.function.Consumer;

class Anandaa implements Consumer<String>
{

	public void accept(String t ) {
		
		Consumer<String> xx =(i) -> {System.out.println("upper is:  " +i.toUpperCase());};
		
		Consumer<String > xy = (j) -> {System.out.println("length is:   "+ j.length());};
		
		Consumer<String> xz = xx.andThen(xy);
		
		
		xz.accept(t);
		
		
		
	}
	
}

public class ConsumerEx3 {

	public static void main(String[] args) {
		
		
		Anandaa nn = new Anandaa();
		nn.accept("anand");
		

	}

}
