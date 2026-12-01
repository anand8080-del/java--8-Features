package java_codes.ReflectionApi_In_Java;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;

public class ReflectionApi3 {

	public static void main(String[] args) throws ClassNotFoundException, NoSuchMethodException, SecurityException, InstantiationException, IllegalAccessException, IllegalArgumentException, InvocationTargetException, NoSuchFieldException {
		        // Field using a reflection
		//System.out.println(Employyy.class);
		
		Class<?> c1 = Class.forName("java_codes.ReflectionApi_In_Java.Employyy");
		
		Field [] fe = c1.getDeclaredFields();
		
		for(Field c : fe)
		{
			//System.out.println(c);
			//System.out.println(c.getType());	
		}
		
		Field fe1 = c1.getDeclaredField("salary");
		Field fe2 = c1.getDeclaredField("name");
		Field fe3 = c1.getDeclaredField("Email");

		fe1.setAccessible(true);  // salary is private becouse of this i have to set this to Accessible
			
		Constructor<?> ce = c1.getDeclaredConstructor(double.class,String.class,String.class);
		
		ce.setAccessible(true);
		
		Employyy em = (Employyy) ce.newInstance(40000.00,"anand","anandjagtap8080@gmail.com");	
		
		System.out.println(em);
		
		System.out.println(em.name);

	}

}

class Employyy
{
	private double salary;
	public String name;
	public String Email;
	
	private Employyy(double salary,String name,String Email)
	{
		this.salary=salary;
		this.name=name;
		this.Email=Email;
		
		System.out.println("your are a software developer");
		
	}
	
	public String toString()
	{
		return this.salary+" "+this.name+" "+this.Email;
	}
	
	
}


