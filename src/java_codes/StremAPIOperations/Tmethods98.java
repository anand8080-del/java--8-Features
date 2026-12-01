package java_codes.StremAPIOperations;

import java.util.List;

class Student222
{
	int marks;
	String name;
	
	public int getmarks(int i)
	{
		return i+20;
	}
}

public class Tmethods98 {

	public static void main(String[] args) {
		
		Student222 xx1 = new Student222();
		
		List<Integer> x1 = List.of(10,20,30,40,50,60,70,80,6,0);
		
		x1.stream()
		.map(xx1::getmarks)
		.forEach(System.out::println);
	

	}

}
