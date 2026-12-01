package java_codes.StremAPIOperations;

import java.util.List;

class Method_reff
{
	public static boolean anand(int i)
	{
		//System.out.println(i);
		return i>30;
		
	}
	
	public static void sama(int i)
	{
		System.out.println(i*2);
	}
	
	public static int anna(int i ,int j)
	{
		return i+j;
	}
}

public class Tmethods95 {

	public static void main(String[] args) {
		
		int sum=  List.of(10,20,30,40,50)
				.stream()
				.filter(Method_reff::anand)
				//.forEach(Method_reff::sama);
				.reduce(0, Method_reff::anna);
		          System.out.println(sum);
		 
		 //:: eliminator name give the method refferance to the lamda
	}

}
