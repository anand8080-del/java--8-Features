package java_codes.InterfaceComparator;

import java.util.Comparator;
import java.util.List;

public class Two {

	public static void main(String[] args) {
		// METHODS INSIDE THE COMPARATOR INTERFACE
		
		Comparator<Double> c1 = ((i,j) -> { return (int) (i-j);});
	
		Comparator<Double> res=c1.reversed();
		System.out.println(res.compare(50.56, 20.23));
		
		
		//Next concepts watch LATER
		
	}
	
}

