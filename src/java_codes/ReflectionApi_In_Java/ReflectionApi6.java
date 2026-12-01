package java_codes.ReflectionApi_In_Java;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class ReflectionApi6 {

	public static void main(String[] args) throws ClassNotFoundException, NoSuchMethodException, SecurityException, InstantiationException, IllegalAccessException, IllegalArgumentException, InvocationTargetException, NoSuchFieldException {
		
		//System.out.println(Anandaa.class);
		Class<?> c1 = Class.forName("java_codes.ReflectionApi_In_Java.Anandaa");
		
		Constructor<?> ctr = c1.getDeclaredConstructor();
		
		Anandaa xx = (Anandaa) ctr.newInstance();
		
		Method M1 [] = c1.getDeclaredMethods();
		for(Method m : M1)
		{
			//System.out.println(m);
		}
		
		Field f1 = c1.getDeclaredField("Email");
		Field f2 = c1.getDeclaredField("name");

		Field f3 = c1.getDeclaredField("id");

		f1.setAccessible(true);
		
		Method M2 = c1.getDeclaredMethod("Anand", String.class);
		M2.invoke(xx, "anandjagtap8080@gmail.com");
		
		Method M3 = c1.getDeclaredMethod("Anand1",int.class,String.class);
		M3.setAccessible(true);
		M3.invoke(xx, 1010,"Anand");
		
		System.out.println(f1.get(xx));
		System.out.println(xx.id);
		System.out.println(xx.name); 
		
		
		
		
		

	}

}

class Anandaa
{
	
	public int id;
	public String name;
	private String Email;
	
	public void Anand(String Email)
	{
		this.Email=Email;
		System.out.println("this is your private Field Email");
		
	}
	
	private void Anand1(int id,String name)
	{
		this.id=id;
		this.name=name;
		System.out.println("this your Private method Anand1");
	}
	
	
}
