package java_codes.ReflectionApi_In_Java;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class ReflectionApi5 {
	
	public static void main(String[] args) throws ClassNotFoundException, NoSuchMethodException, SecurityException, InstantiationException, IllegalAccessException, IllegalArgumentException, InvocationTargetException, NoSuchFieldException {
		
		                         //method using reflection 
		Class<?> c1 = Class.forName("java_codes.ReflectionApi_In_Java.Stu");
		
		
		Constructor<?> c2 = c1.getDeclaredConstructor();
		
		Stu str = (Stu) c2.newInstance();
		
		Field f1 = c1.getDeclaredField("id");
		Field f2 = c1.getDeclaredField("name");
		Field f3 = c1.getDeclaredField("Email");
		
		f3.setAccessible(true);
		
//		f1.set(str, 101);
//		f2.set(str, "anand");
		//f3.set(str, "anand@8080");
		
		System.out.println(str);
		
		Method M1= c1.getDeclaredMethod("anand", String.class);
		
		
		M1.invoke(str, "yash");
		
		Method M2= c1.getDeclaredMethod("Anand", int.class,String.class);
		
		M2.setAccessible(true);
		M2.invoke(str,88,"fghjk");
		
		System.out.println(str.id);
		System.out.println(str.name);
		System.out.println(f3.get(str));

		
		
		
		
		

	}

}

class Stu
{
	int id;
	String name;
	private String Email;
	
	public void anand(String Email)
	{System.out.println("(((((((");
		this.Email=Email;
	}
	
	private void Anand(int id,String name)
	{
		System.out.println("*************");
		this.id=id;
		this.name=name;
	}
}
