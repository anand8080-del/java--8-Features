package java_codes.InterfaceFunctional;

import java.util.function.Function;

class Student123
{
	int marks;
	
	Student123(int marks)
	{
		this.marks=marks;
	}
}



public class Function1 {

	public static void main(String[] args) {
	   
		  //xx refferance veriable  // Student123 is the object created with the help of an new keyword

		Function<Integer,String> xy = (i) -> {
			
			Student123 xx = new Student123(i);
			if(xx.marks>=60)
			{
				return "SAMADHAN : THIS IS ALSO FIRST CLASS STUDENT";
			}
			
			return "ANAND : THIS IS NOT A FIRST CLASS STUDENT";
			
			
			
		};
		
		System.out.println(xy.apply(100));
		
		
	}

}
