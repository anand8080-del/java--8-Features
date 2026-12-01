package java_codes.ReflectionApi_In_Java;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;


public class ReflectionApi4 {

	public static void main(String[] args) throws Exception {
		
	  //System.out.println(Anand.class);
		
		Class<?> anand=  Class.forName("java_codes.ReflectionApi_In_Java.Anand");
		
		Constructor<?> c1 = anand.getDeclaredConstructor();
		
		Anand an = (Anand) c1.newInstance(); // new instance object created
		
		Field f1 = anand.getDeclaredField("id");
		Field f2 = anand.getDeclaredField("name");
		Field f3 = anand.getDeclaredField("mail");
		
		f3.setAccessible(true);
		
		f1.set(an, 101);
		f2.set(an, "anand");
		f3.set(an, "anandjagtap8080@gmail.com");
		
		System.out.println(an);

		
	}
}

class Anand
{
	int id;
	String name ;
	private String mail;
	
	public String toString()
	{
		return this.id+" " +this.name+" "+this.mail;
	}
	
}


