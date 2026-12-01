package streamapi;

import java.lang.reflect.Constructor;


class Reflection
{
	int id;
	String name;	
	private double salary;
	
	public Reflection(int id ,String name)
	{
		this.id=id;
		this.name=name;
	}
	
	
	public Reflection(double salary)
	{
		
		System.out.println("heyyy i am calling the private fields....");
		this.salary=salary;

	}
	
	
}

public class B1ReflectionApi1 {

	public static void main(String[] args) throws Exception{
		
		Class<?> c1 = Class.forName("streamapi.Reflection"); 
		
		Constructor<?>[] c2 = c1.getConstructors();
		
		for(Constructor<?> c3 : c2)
		{
			System.out.println(c3.getName());
			System.out.println(c3.getParameterCount());
			System.out.println(c3.getParameterTypes());
		}
		
		System.out.println("++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++");
		
		Constructor<?> cs = c1.getDeclaredConstructor(double.class);
		
		
		cs.setAccessible(true);
		
		System.out.println(cs);
		
		
		Reflection rs = (Reflection) cs.newInstance(10.02);
		
		System.out.println(rs);
	}
}
