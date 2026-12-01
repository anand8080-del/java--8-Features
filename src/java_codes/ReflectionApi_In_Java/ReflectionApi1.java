package java_codes.ReflectionApi_In_Java;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

public class ReflectionApi1 {

	public static void main(String[] args) throws ClassNotFoundException, NoSuchMethodException, SecurityException, InstantiationException, IllegalAccessException, IllegalArgumentException, InvocationTargetException {
		            // Constructor using reflrction
		//System.out.println(Students.class);
		
		Class<?> a1 = Class.forName("java_codes.ReflectionApi_In_Java.Students");
		
		Constructor<?>[] ar = a1.getDeclaredConstructors();
		
		Constructor<?> arr2 = a1.getDeclaredConstructor(int.class);
		
		Constructor<?> arr3 = a1.getDeclaredConstructor();
		
		arr2.setAccessible(true);
		
		//Students st = (Students) new Students(10);
		
		Students st1 = (Students) arr2.newInstance(11);
		Students st4 = (Students) arr3.newInstance();

		
		
		for(Constructor<?> ar1 : ar)
		{
			//System.out.println(ar1);
			//System.out.println(ar1.getName());
			//System.out.println(ar1.getParameterCount());
			
		}
		
		

	}

}

class Students
{
	
	String name;
	private int fees;
	
	public Students(int  fees)
	{
		System.out.println("heyy am here ");
		this.fees=fees;
	}
	
	public Students()
	{
		System.out.println("this is the non parameterised Constructor");
		
	}
	
	public Students(String name)
	{
		this.name=name;
		
	}
}
