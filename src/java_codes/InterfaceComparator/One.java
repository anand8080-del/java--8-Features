package java_codes.InterfaceComparator;

import java.util.Comparator;

class Anand implements Comparator<Integer>
{
	public int compare(Integer i1,Integer i2)
	{
		return Integer.compare(i2, i1);
	}
	
}

public class One {

	public static void main(String[] args) {
		Anand a1 = new Anand();
		System.out.println(a1.compare(3, 20));
		
//		i1<i2 => -1 (negative o/p)
//		i1>12 => 1	(positive o/p)
//		i1==i2 => 0
				

	}

}
