package streamapi;

import java.io.FileDescriptor;
import java.lang.reflect.Field;
import java.util.jar.Attributes.Name;

class Student
{
	String name;
	String email;
	private double fee;

   private Student(String name , String email, double fee)
   {
	   this.name=name;
	   this.email=email;
	   this.fee=fee;
   }
   
   public String toString()
   {
	   return "the name is "+name + " the email of the Student is "+email + " the fee Structure of the student as per the cast is " + fee;
   }
   
   
}  

public class B1ReflectionApi2 {

	public static void main(String[] args) throws Exception{
		
		System.out.println(B1ReflectionApi2.class);
		
		System.out.println("=========================SEPERATOR============================");
		
		
		Class<?> fs = Class.forName("streamapi.B1ReflectionApi2");
		
		
	     Field []f1 = fs.getDeclaredFields();
	     
	     for(Field cc : f1)
	     {
	    	 
	    	   System.out.println(cc);
	    	   System.out.println(cc.getType());
	    	   System.out.println(cc.getName());
	    	   System.out.println(cc.getDouble(f1));
	    	  
	     }
		
		
	}
}
