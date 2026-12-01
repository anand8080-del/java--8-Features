package streamapi;

import java.util.List;

                //METHOD REFFERANCE ONCE YOU WRITE THE METHOD YOU CAN REUSE IT AGAIN AND aGAIN

class Kuli
{
	public static boolean info(int age)
	{
		return age>18;
	}
	
	
	public static void infoPrint(int i)
	{
		System.out.println("you are Eligible  for the work "+i);
	}
}



public class A3StreaAPIOperations8 {
	
	public static void main(String[] args) {
		
		List<Integer> list = List.of(10,15,18,20,30,40,50);
		list.stream()
		.filter(Kuli::info)
		.forEach(Kuli::infoPrint);
		
	}

}
