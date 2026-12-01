package streamapi;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;


class Student55
{
	int roll;
	String name;
	private String email;
	
	public void info(int roll , String email )
	{
		this.roll=roll;
		this.email=email;
	}
	
	private void info2(String name)
	{
		this.name=name;
	}
	
}

public class B1ReflectionApi4 {

	public static void main(String[] args) throws ClassNotFoundException, NoSuchMethodException, SecurityException, InstantiationException, IllegalAccessException, IllegalArgumentException, InvocationTargetException, NoSuchFieldException {
		
		System.out.println(Student55.class);
		
		Class<?> cc = Class.forName("streamapi.Student55");
		
		Constructor<?> c1 = cc.getDeclaredConstructor();
		
		Student55 std = (Student55) c1.newInstance();
		
		Field f1 = cc.getDeclaredField("roll");
		Field f2 = cc.getDeclaredField("name");
		Field f3 = cc.getDeclaredField("email");
		
		f3.setAccessible(true);
		
		f1.set(std, "102");
		f2.set(std, "ANAND");
		f3.set(std, "anandjagtap8080@gmail.com");
		
		
		System.out.println(std);
	}
}
