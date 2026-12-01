package streamapi;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;

class Student44
{
	int roll;
	String name;
	private String email;
	
	public String toString()
	{
		return roll+" "+name+" "+email;
	}
	
}

public class B1ReflectionApi3 {

	
public static void main(String[] args) throws ClassNotFoundException, NoSuchMethodException, SecurityException, InstantiationException, IllegalAccessException, NoSuchFieldException, IllegalArgumentException, InvocationTargetException {
		
		System.out.println(Student44.class);
		
		Class<?> c1 = Class.forName("streamapi.Student44");
		
	    Constructor<?> c2 = c1.getDeclaredConstructor();
	    
	    Student44 std = (Student44)c2.newInstance();
 		
		Field f1 = c1.getDeclaredField("roll");
		Field f2 = c1.getDeclaredField("name");
		Field f3 = c1.getDeclaredField("email");
		
		f3.setAccessible(true);
		
		f1.set(std, 101);
		f2.set(std, "Anand");
		f3.set(std, "anandjagtap214@gmail.com");
		
		
		System.out.println(std);
		
		
		
			}
}
