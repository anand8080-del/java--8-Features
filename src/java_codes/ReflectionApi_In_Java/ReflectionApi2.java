package java_codes.ReflectionApi_In_Java;

import java.lang.reflect.Constructor;

public class ReflectionApi2 {

	public static void main(String[] args) throws Exception {
		
		//System.out.println(String.class);
		
		Class<?> c1 = Class.forName("java.lang.String");
		
		Constructor<?> [] arr = c1.getDeclaredConstructors();
		//package import java.reflect.Constructor
		int num=0;
		for(Constructor<?> c2: arr)
		{
			System.out.println(c2);
			num++;
		}
		
		Constructor<?> c2 = c1.getDeclaredConstructor(char[].class);
		
		System.out.println(c2);
		
		String str = (String) c2.newInstance(
				
				new char[] {'a','n','u','u','u'}
				
				);
		
		System.out.println(str);
		
		
		
		
		
		
		

	}

}
