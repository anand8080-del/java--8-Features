package java_codes.StremAPIOperations;

import java.util.List;



class Method_refferance
{
	public boolean anand(int i)
	{
		return i>=5;
	}
	
	public int anandd(int k)
	{
		return k+66;
	}
	
//	public int anand1(int l , int j)
//	{
//		return 	l*j;
//	}
	
	public void anand2(int i)
	{
		System.out.println(i*2);
	}
}

public class Tmethods96 {

	public static void main(String[] args) {
		
		Method_refferance xx = new Method_refferance();
		
		List.of(1,2,3,4,5,6,7,8,9)
		.stream()
		.filter(xx::anand)
		.map(xx::anandd)
		//.reduce(1, xx::anand1);
		.forEach(System.out::println);
		
		//System.out.println(sum);
	}

}
