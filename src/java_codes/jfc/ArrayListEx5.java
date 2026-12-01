package java_codes.jfc;

import java.util.ArrayList;

class Student 
{
	int roll;
	String name;
	String Email;
	
	public String toString()
	{
		return this.roll+"  "+this.name+"  "+this.Email;
	}
	
}


                              

public class ArrayListEx5 {

	public static void main(String[] args) {
		
		ArrayList<Student> list1 = new ArrayList<Student>();
		
		Student xx = new Student();   
		xx.roll=10;
		xx.name="Anand";
		xx.Email="anand8080@gmail.com";
		
		list1.add(xx);                 // index 1 inside the list1
		
	    Student xy = new Student();    
	    xy.roll=11;
	    xy.name="Samadhan";
	    xy.Email="samadhan22@gmail.com";
	    
	    list1.add(xy);                  // index 2 inside the list
	    System.out.println(list1);
		
		
		
			}

}
